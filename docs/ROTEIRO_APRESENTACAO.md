# Roteiro da apresentação (15 a 20 min)

> Dica: deixe o VS Code aberto com o terminal e o `README.md` visíveis. Rode as opções do menu na ordem abaixo.

| Tempo | O que fazer | O que falar |
|---|---|---|
| 0–2 min | Abrir o README, seção 1 | Apresente o problema: montar PCs de várias categorias, com peças compatíveis, variações e grande volume. |
| 2–4 min | Menu **7** (sem padrões) | Mostre o construtor com 10 parâmetros, o "Frankenstein" DDR5+DDR4 aceito sem erro, a cópia que altera o original e o `switch` que precisa ser editado. **Este é o "antes".** |
| 4–7 min | Menu **1** + código de `ComputadorBuilder` | **Builder.** Mostre o encadeamento, a validação em `construir()` e o Diretor com receitas. Compare com o construtor telescópico. |
| 7–10 min | Menu **2** + `FabricaComponentes` / `MontadorComputador` | **Abstract Factory.** O mesmo `montarAvancado()` gera 3 categorias. Misturar fábricas gera erro. A compatibilidade está garantida. |
| 10–12 min | Menu **3** + `Computador.clonar()` | **Prototype.** Clone com GPU trocada; o original fica intacto; o processador é o mesmo objeto (cópia barata, pois as peças são imutáveis). |
| 12–14 min | Menu **4** + `ComponenteFlyweightFactory.obter()` | **Flyweight.** 1000 pedidos e 5 objetos contra 1000. Explique intrínseco (`Componente`) e extrínseco (`slot`). Conte o bug Home/Pro da chave e mostre o commit. |
| 14–16 min | Menu **5** + `IteradorSequencial` | **Iterator.** O `EnumMap` é privado. Mostre o `IteradorPorTipo`, que foi adicionado sem mudar clientes, e o `for-each`. |
| 16–18 min | Menu **6** + `git show --stat` do commit Workstation | **Mudança de requisito / desafio.** Uma classe nova e nenhuma fábrica alterada. Três configurações diferentes. |
| 18–20 min | Diagrama UML | Resuma onde cada padrão está e abra para perguntas. |

## Trecho sugerido para explicar ao vivo

`MontadorComputador.montarAvancado()` junta três padrões em poucas linhas:

```java
return ComputadorBuilder.novo()                       // Builder
        .nome(nome)
        .categoria(fabrica.getCategoria())
        .processador(fabrica.criarProcessador())       // Abstract Factory
        .memoria(fabrica.criarMemoria(), 4)            // (as peças vêm do pool Flyweight)
        .armazenamento(fabrica.criarArmazenamento())
        .armazenamento(fabrica.criarArmazenamentoSecundario())
        .placaDeVideo(fabrica.criarPlacaDeVideo())
        .sistemaOperacional(fabrica.criarSistemaOperacional())
        .construir();                                  // validação única
```

## Perguntas prováveis

- **Por que o clone não faz cópia profunda das peças?** Porque `Componente` é imutável e compartilhado pelo Flyweight. Copiar seria desperdício e não traria segurança extra. As listas, que são mutáveis, são copiadas.
- **Builder e Abstract Factory não fazem a mesma coisa?** Não. A fábrica decide **quais** peças (a família). O Builder decide **como** montar (passos, quantidades, validação). O Diretor combina os dois.
- **Adicionar um novo tipo de peça (ex.: fonte) quebra o quê?** Exige um método novo em `FabricaComponentes` e em todas as fábricas. Essa é a limitação conhecida do Abstract Factory: é fácil adicionar famílias e difícil adicionar produtos.
- **Por que o Flyweight não é um Singleton?** O pool é injetado nas fábricas. Isso permite pools separados nas demonstrações e nos testes, e as estatísticas de cada demo não se misturam.
