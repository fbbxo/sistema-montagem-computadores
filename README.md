# Sistema de Montagem e Configuração de Computadores

Projeto 2 da disciplina **Padrões de Projeto** (IFTO, CST em Sistemas para Internet).

Sistema em Java que monta computadores das categorias **Gamer**, **Escritório**, **Servidor** e **Workstation**, permite clonar configurações, percorrer seus componentes e compartilhar objetos de peças repetidas. Ele aplica os padrões **Builder**, **Abstract Factory**, **Prototype**, **Flyweight** e **Iterator**.

---

## 1. O problema

Uma loja de informática monta computadores sob encomenda. O sistema precisa resolver estes pontos:

| Necessidade | Dificuldade sem padrões |
|---|---|
| Um computador tem muitas peças, algumas repetidas (vários pentes de memória, vários discos) | Construtor com 10 parâmetros, vários `null`, ordem fácil de errar |
| As peças precisam ser **compatíveis** (um processador DDR5 não funciona com memória DDR4) | Nada impede misturar peças de categorias diferentes |
| Novas categorias aparecem (ex.: Workstation) | Um `switch` por categoria que precisa ser editado a cada novidade |
| O vendedor quer partir de uma configuração pronta e trocar só uma peça | Cópia manual campo a campo, com risco de compartilhar listas sem querer |
| Um laboratório pede 200 PCs idênticos | 1000 objetos de peças idênticos na memória |
| Vários lugares precisam percorrer as peças (custo, ficha técnica, relatórios) | Clientes acessam as listas internas e quebram quando a estrutura muda |

O pacote `antes` contém um **anti-exemplo executável** (`ComputadorSemPadroes` e `LojaSemPadroes`). A opção 7 do menu mostra esses problemas acontecendo.

---

## 2. Padrões aplicados

### 2.1 Builder: `ComputadorBuilder` e `MontadorComputador`

- **Problema antes:** o construtor telescópico `new ComputadorSemPadroes("PC", cpu, mem, mem, null, null, ssd, null, gpu, so)` é ilegível, aceita peças faltando e não valida nada.
- **Por que o Builder:** o objeto é complexo, montado em etapas e com partes repetidas. É exatamente o cenário do padrão.
- **Como foi aplicado:**
  - `ComputadorBuilder` tem um método com nome claro para cada passo (`processador()`, `memoria(pente, 2)`, `armazenamento()`...). Os métodos podem ser encadeados.
  - `construir()` valida **uma única vez** se não falta peça e se a memória é compatível com o processador. Também atribui os slots (`DIMM_1`, `DISCO_2`, `PCIe_x16`...).
  - `MontadorComputador` é o **Diretor**. Ele guarda as receitas `montarPadrao()` (2 pentes, 1 disco) e `montarAvancado()` (4 pentes, 2 discos).
- **Melhoria:** o código fica legível, é impossível criar um computador incompleto ou incompatível, e as receitas podem ser reutilizadas por qualquer categoria.

### 2.2 Abstract Factory: `FabricaComponentes` e as fábricas concretas

- **Problema antes:** `LojaSemPadroes.montar(categoria)` usa um `switch` com `new` em todas as peças. Nada impede pegar o processador do Gamer com a memória do Escritório (a opção 7 mostra um "Frankenstein" DDR5 + DDR4 montado sem erro). Uma nova categoria exige editar esse método.
- **Por que o Abstract Factory:** o problema é criar **famílias de objetos relacionados que precisam ser usados juntos**.
- **Como foi aplicado:** a interface `FabricaComponentes` tem os métodos `criarProcessador()`, `criarMemoria()` e outros. As implementações são `FabricaGamer` (DDR5, RTX), `FabricaEscritorio` (DDR4, vídeo integrado), `FabricaServidor` (Xeon, memória ECC, Ubuntu Server) e `FabricaWorkstation`. O Diretor recebe **uma** fábrica, então todas as peças de uma máquina vêm da mesma família.
- **Melhoria:** a compatibilidade é garantida por construção. Uma nova família é só uma nova classe (princípio Aberto/Fechado, veja a seção 5).

### 2.3 Prototype: `ConfiguracaoPrototype`, `Computador.clonar()` e `CatalogoDeConfiguracoes`

- **Problema antes:** para fazer "o mesmo Gamer, mas com uma RTX 4080", seria preciso refazer todos os passos ou copiar campo a campo. A cópia manual de `ComputadorSemPadroes.copiar()` reaproveita a lista de memórias do original. Alterar a cópia altera o original (a demonstração 7 mostra isso).
- **Por que o Prototype:** queremos criar novos objetos **a partir de um existente**, sem conhecer como ele foi montado.
- **Como foi aplicado:**
  - `Computador` implementa `ConfiguracaoPrototype.clonar()`. O clone recebe **listas novas**, mas reaproveita os objetos `Componente`. Eles são imutáveis e compartilhados pelo Flyweight, então a cópia é barata e segura.
  - Depois de clonar, `renomear()`, `substituirComponente()` e `adicionarArmazenamento()` alteram só o que se deseja. A troca também respeita as regras de compatibilidade.
  - `CatalogoDeConfiguracoes` é o **registro de protótipos** ("gamer-vitrine", "pc-laboratorio"...). Ele sempre devolve uma cópia, nunca o modelo.
- **Melhoria:** variações saem em uma linha, o original fica intacto e não há código de cópia espalhado pelo sistema.

### 2.4 Flyweight: `ComponenteFlyweightFactory`

- **Problema antes:** montar 200 PCs de laboratório com `LojaSemPadroes` cria **1000 objetos** de peças idênticas.
- **Por que o Flyweight:** há uma grande quantidade de objetos equivalentes, e o estado deles pode ser dividido em compartilhável e não compartilhável.
- **Como foi aplicado:**
  - **Estado intrínseco** (compartilhado): o `Componente` (fabricante, modelo, preço, especificações). É imutável.
  - **Estado extrínseco** (por máquina): o slot onde a peça está. Fica em `ComponenteInstalado`.
  - `ComponenteFlyweightFactory` guarda as peças em um `Map` e devolve sempre o mesmo objeto para peças idênticas. As fábricas concretas obtêm suas peças por ela.
- **Melhoria:** 200 PCs usam **5 objetos** de peça em vez de 1000 (opção 4 do menu).
- **Lição aprendida (histórico do Git):** a primeira versão usava a chave `fabricante|modelo`. Com isso, o "Windows 11 **Pro**" do Escritório recebia o objeto do "Windows 11 **Home**" do Gamer. A chave passou a conter **todo** o estado intrínseco (commit *"Corrige Flyweight..."*). Um flyweight só pode ser compartilhado se for realmente idêntico.

### 2.5 Iterator: `ComponenteIterator`, `IteradorSequencial` e `IteradorPorTipo`

- **Problema antes:** em `ComputadorSemPadroes` as listas são públicas (`pc.memorias`, `pc.discos`, `pc.placaDeVideo`). Cada cliente precisa de um laço diferente para cada lista, e qualquer mudança de estrutura quebra todos os clientes.
- **Por que o Iterator:** é preciso percorrer uma coleção **sem expor sua representação interna**.
- **Como foi aplicado:**
  - Internamente, `Computador` guarda as peças em um `EnumMap<TipoComponente, List<ComponenteInstalado>>`, que é privado.
  - `criarIterator()` devolve um `IteradorSequencial`, que sabe navegar no mapa de listas.
  - `criarIterator(TipoComponente)` devolve um `IteradorPorTipo`, que filtra outro iterador. Ele foi adicionado sem mudar nenhum cliente.
  - `ComponenteIterator` estende `java.util.Iterator`, por isso `for (ComponenteInstalado c : computador)` também funciona.
  - O custo total, a memória total e a ficha técnica são calculados percorrendo com o iterador.
- **Melhoria:** a estrutura interna pode mudar (para lista, mapa por slot, árvore...) sem afetar quem percorre. Novas formas de percorrer são novas classes.

---

## 3. Diagrama UML

![Diagrama UML](docs/diagrama-uml.png)

O código-fonte do diagrama (Mermaid) está em [`docs/diagrama-uml.mmd`](docs/diagrama-uml.mmd). Os estereótipos `«...»` indicam o papel de cada classe em cada padrão.

| Padrão | Classes |
|---|---|
| Builder | `ComputadorBuilder` (Builder), `MontadorComputador` (Diretor), `Computador` (Produto) |
| Abstract Factory | `FabricaComponentes`, `FabricaGamer`, `FabricaEscritorio`, `FabricaServidor`, `FabricaWorkstation` |
| Prototype | `ConfiguracaoPrototype`, `Computador`, `CatalogoDeConfiguracoes` |
| Flyweight | `ComponenteFlyweightFactory`, `Componente` e subclasses (intrínseco), `ComponenteInstalado` (extrínseco) |
| Iterator | `ComponenteIterator`, `IteradorSequencial`, `IteradorPorTipo`, `Computador` (agregado) |

---

## 4. Estrutura de pacotes

```
src/br/edu/ifto/montagem/
├── app/                  Main (menu), Demonstracoes, Console
├── modelo/               Componente, Processador, Memoria, Armazenamento, PlacaDeVideo,
│                         SistemaOperacional, ComponenteInstalado, Computador,
│                         TipoComponente, TipoMemoria, RegrasDeCompatibilidade,
│                         ConfiguracaoInvalidaException
├── builder/              ComputadorBuilder, MontadorComputador
├── fabrica/              FabricaComponentes, FabricaGamer, FabricaEscritorio, FabricaServidor
│   └── workstation/      FabricaWorkstation   (desafio adicional)
├── flyweight/            ComponenteFlyweightFactory
├── prototype/            ConfiguracaoPrototype, CatalogoDeConfiguracoes
├── iterator/             ComponenteIterator, IteradorSequencial, IteradorPorTipo
└── antes/                ComputadorSemPadroes, LojaSemPadroes  (anti-exemplos para comparação)
```

---

## 5. Mudança de requisito: nova família Workstation (desafio adicional)

**Novo requisito:** a loja passou a vender estações de trabalho para CAD, renderização 3D e edição de vídeo.

**O que foi feito:** foi criada **uma única classe nova**, `fabrica/workstation/FabricaWorkstation`, que implementa `FabricaComponentes`. Além dela, só a demonstração e uma linha do menu mudaram. O commit *"Mudança de requisito: nova família Workstation..."* prova isso:

```
src/br/edu/ifto/montagem/app/Demonstracoes.java    | 25 +++
src/br/edu/ifto/montagem/app/Main.java             |  3 +
.../fabrica/workstation/FabricaWorkstation.java    | 65 +++++++
```

`FabricaGamer`, `FabricaEscritorio`, `FabricaServidor`, `ComputadorBuilder`, `MontadorComputador` e `Computador` não foram tocados. A opção 6 do menu monta **três configurações diferentes** da família:

1. **Workstation Engenharia CAD**: receita padrão do Diretor (64 GB).
2. **Workstation Edição de Vídeo 8K**: receita avançada (128 GB, 2 SSDs).
3. **Workstation Render 3D**: clone da configuração 2 com a GPU trocada (Prototype).

Sem os padrões, seria preciso adicionar um `case "workstation"` no `switch` de `LojaSemPadroes`, mexendo em código que já funcionava.

---

## 6. Como executar

**Pré-requisito:** JDK 17 ou superior.

### No Visual Studio Code
1. Instale o **Extension Pack for Java** (Microsoft).
2. Abra a pasta do projeto (`File > Open Folder`).
3. Abra a aba **Run and Debug** (Ctrl+Shift+D) e escolha uma das opções:
   - **Executar sistema (menu interativo)**
   - **Executar todas as demonstrações**
4. Ou abra `src/br/edu/ifto/montagem/app/Main.java` e clique em **Run** acima do `main`.

### Pelo terminal
Linux/macOS:
```bash
./executar.sh            # menu interativo
./executar.sh --todos    # todas as demonstrações
```
Windows:
```bat
executar.bat
executar.bat --todos
```

### Menu
```
 1 - Builder: montagem passo a passo
 2 - Abstract Factory: famílias Gamer / Escritório / Servidor
 3 - Prototype: clonar configuração e alterar peças
 4 - Flyweight: laboratório com 200 PCs compartilhando peças
 5 - Iterator: percorrer componentes
 6 - Desafio: nova família Workstation
 7 - Como seria SEM os padrões (comparação)
 9 - Executar todas as demonstrações
 0 - Sair
```

Cada configuração é exibida com a descrição completa (peça, slot e especificações) e o **custo estimado**.
