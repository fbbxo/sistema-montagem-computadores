package br.edu.ifto.montagem.app;

import br.edu.ifto.montagem.antes.ComputadorSemPadroes;
import br.edu.ifto.montagem.antes.LojaSemPadroes;
import br.edu.ifto.montagem.builder.ComputadorBuilder;
import br.edu.ifto.montagem.builder.MontadorComputador;
import br.edu.ifto.montagem.fabrica.FabricaComponentes;
import br.edu.ifto.montagem.fabrica.FabricaEscritorio;
import br.edu.ifto.montagem.fabrica.FabricaGamer;
import br.edu.ifto.montagem.fabrica.FabricaServidor;
import br.edu.ifto.montagem.fabrica.workstation.FabricaWorkstation;
import br.edu.ifto.montagem.flyweight.ComponenteFlyweightFactory;
import br.edu.ifto.montagem.iterator.ComponenteIterator;
import br.edu.ifto.montagem.modelo.ComponenteInstalado;
import br.edu.ifto.montagem.modelo.Computador;
import br.edu.ifto.montagem.modelo.ConfiguracaoInvalidaException;
import br.edu.ifto.montagem.modelo.TipoComponente;
import br.edu.ifto.montagem.modelo.TipoMemoria;
import br.edu.ifto.montagem.prototype.CatalogoDeConfiguracoes;

import java.util.ArrayList;
import java.util.List;

/** Cada método demonstra um padrão (ou um requisito) do projeto. */
public class Demonstracoes {

    // ------------------------------------------------------------------ 1. Builder
    public void builder() {
        Console.titulo("1. BUILDER - montagem passo a passo");
        ComponenteFlyweightFactory pool = new ComponenteFlyweightFactory();

        Console.subtitulo("Montagem manual, peça por peça (cliente escolhe cada passo):");
        Computador sobMedida = ComputadorBuilder.novo()
                .nome("PC do Streamer")
                .categoria("Personalizado")
                .processador(pool.processador("AMD", "Ryzen 9 7900X", 2899.00, 12, 4.7, TipoMemoria.DDR5))
                .memoria(pool.memoria("Corsair", "Vengeance 32GB DDR5", 799.90, 32, TipoMemoria.DDR5, 6000), 2)
                .armazenamento(pool.armazenamento("WD", "Black SN850X 2TB", 1199.00, 2000, "SSD NVMe Gen4"))
                .placaDeVideo(pool.placaDeVideo("AMD", "Radeon RX 7900 XT", 4999.00, 20, false))
                .sistemaOperacional(pool.sistemaOperacional("Microsoft", "Windows 11", 899.00, "Home"))
                .construir();
        System.out.println(sobMedida.getFichaTecnica());

        Console.subtitulo("Diretor (MontadorComputador) reutilizando receitas prontas:");
        MontadorComputador montador = new MontadorComputador(new FabricaGamer(pool));
        System.out.println(montador.montarPadrao("Gamer Entrada").getFichaTecnica());

        Console.subtitulo("O Builder valida antes de entregar o produto:");
        try {
            ComputadorBuilder.novo().nome("Sem peças")
                    .processador(pool.processador("Intel", "Core i3-13100", 749.90, 4, 3.4, TipoMemoria.DDR4))
                    .construir();
        } catch (ConfiguracaoInvalidaException e) {
            Console.info("ERRO esperado: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------ 2. Abstract Factory
    public void abstractFactory() {
        Console.titulo("2. ABSTRACT FACTORY - famílias de componentes compatíveis");
        ComponenteFlyweightFactory pool = new ComponenteFlyweightFactory();
        List<FabricaComponentes> fabricas = List.of(
                new FabricaGamer(pool), new FabricaEscritorio(pool), new FabricaServidor(pool));

        Console.subtitulo("O MESMO código monta as três categorias; só muda a fábrica:");
        for (FabricaComponentes fabrica : fabricas) {
            Computador pc = new MontadorComputador(fabrica).montarAvancado(fabrica.getCategoria() + " Avançado");
            System.out.println(pc.getFichaTecnica());
        }

        Console.subtitulo("Misturando famílias à mão (sem a fábrica), o erro aparece:");
        FabricaComponentes gamer = fabricas.get(0);
        FabricaComponentes escritorio = fabricas.get(1);
        try {
            ComputadorBuilder.novo().nome("Frankenstein")
                    .processador(gamer.criarProcessador())          // DDR5
                    .memoria(escritorio.criarMemoria(), 2)          // DDR4  -> incompatível!
                    .armazenamento(gamer.criarArmazenamento())
                    .placaDeVideo(gamer.criarPlacaDeVideo())
                    .sistemaOperacional(gamer.criarSistemaOperacional())
                    .construir();
        } catch (ConfiguracaoInvalidaException e) {
            Console.info("ERRO esperado: " + e.getMessage());
            Console.info("Com uma única fábrica por máquina, essa mistura nunca acontece.");
        }
    }

    // ------------------------------------------------------------------ 3. Prototype
    public void prototype() {
        Console.titulo("3. PROTOTYPE - clonar uma configuração e alterar só algumas peças");
        ComponenteFlyweightFactory pool = new ComponenteFlyweightFactory();
        CatalogoDeConfiguracoes catalogo = criarCatalogo(pool);
        Console.info("Configurações no catálogo: " + catalogo.getChaves());

        Computador original = catalogo.obterCopia("gamer-vitrine");
        Computador variacao = original.clonar()
                .renomear("Gamer Vitrine - versão RTX 4080")
                .substituirComponente(pool.placaDeVideo("NVIDIA", "GeForce RTX 4080 Super", 7499.00, 16, false))
                .adicionarArmazenamento(pool.armazenamento("Seagate", "BarraCuda 4TB", 549.90, 4000, "HD SATA 5400rpm"));

        Console.subtitulo("Original:");
        System.out.println(original.getFichaTecnica());
        Console.subtitulo("Clone com placa de vídeo trocada e um HD a mais:");
        System.out.println(variacao.getFichaTecnica());

        Console.subtitulo("Verificações:");
        Console.info("Original e clone são objetos diferentes?       " + (original != variacao));
        Console.info("Original continua com a placa antiga?          "
                + primeiro(original, TipoComponente.PLACA_DE_VIDEO).getComponente().getModelo());
        Console.info("Processador é o MESMO objeto (compartilhado)?  "
                + (primeiro(original, TipoComponente.PROCESSADOR).getComponente()
                   == primeiro(variacao, TipoComponente.PROCESSADOR).getComponente()));

        Console.subtitulo("A variação também respeita a compatibilidade:");
        try {
            original.clonar().substituirComponente(
                    pool.memoria("Crucial", "Basics 8GB DDR4", 159.90, 8, TipoMemoria.DDR4, 3200));
        } catch (ConfiguracaoInvalidaException e) {
            Console.info("ERRO esperado: " + e.getMessage());
        }
    }

    private CatalogoDeConfiguracoes criarCatalogo(ComponenteFlyweightFactory pool) {
        CatalogoDeConfiguracoes catalogo = new CatalogoDeConfiguracoes();
        catalogo.registrar("gamer-vitrine", new MontadorComputador(new FabricaGamer(pool)).montarPadrao("Gamer Vitrine"));
        catalogo.registrar("pc-laboratorio", new MontadorComputador(new FabricaEscritorio(pool)).montarPadrao("PC Laboratório"));
        catalogo.registrar("servidor-arquivos", new MontadorComputador(new FabricaServidor(pool)).montarAvancado("Servidor de Arquivos"));
        return catalogo;
    }

    // ------------------------------------------------------------------ 4. Flyweight
    public void flyweight() {
        Console.titulo("4. FLYWEIGHT - laboratório com 200 computadores iguais");
        int quantidade = 200;
        ComponenteFlyweightFactory pool = new ComponenteFlyweightFactory();
        MontadorComputador montador = new MontadorComputador(new FabricaEscritorio(pool));

        List<Computador> laboratorio = new ArrayList<>();
        for (int i = 1; i <= quantidade; i++) {
            laboratorio.add(montador.montarPadrao(String.format("LAB-%03d", i)));
        }

        int pecasInstaladas = 0;
        for (Computador pc : laboratorio) {
            pecasInstaladas += pc.quantidadeDeComponentes();
        }

        Console.subtitulo("COM Flyweight:");
        Console.info("Computadores montados:          " + quantidade);
        Console.info("Peças instaladas (com slots):   " + pecasInstaladas);
        Console.info(pool.getRelatorio());
        Console.info("Objetos compartilhados no pool:");
        pool.getObjetosCompartilhados().forEach((chave, c) -> Console.info("   - " + c.getDescricao()));

        Computador pc1 = laboratorio.get(0);
        Computador pc200 = laboratorio.get(quantidade - 1);
        Console.info("LAB-001 e LAB-200 usam o MESMO objeto de processador? "
                + (primeiro(pc1, TipoComponente.PROCESSADOR).getComponente()
                   == primeiro(pc200, TipoComponente.PROCESSADOR).getComponente()));
        Console.info("Mas cada um guarda seu próprio slot (estado extrínseco): "
                + primeiro(pc1, TipoComponente.MEMORIA).getSlot() + ", "
                + segundo(pc1, TipoComponente.MEMORIA).getSlot());

        Console.subtitulo("SEM Flyweight (LojaSemPadroes):");
        LojaSemPadroes.objetosCriados = 0;
        for (int i = 1; i <= quantidade; i++) {
            LojaSemPadroes.montar("escritorio", "LAB-" + i);
        }
        Console.info("Objetos de componente criados:  " + LojaSemPadroes.objetosCriados
                + "  (contra " + pool.getTotalObjetosCriados() + " com Flyweight)");
    }

    // ------------------------------------------------------------------ 5. Iterator
    public void iterator() {
        Console.titulo("5. ITERATOR - percorrer componentes sem expor a estrutura interna");
        ComponenteFlyweightFactory pool = new ComponenteFlyweightFactory();
        Computador servidor = new MontadorComputador(new FabricaServidor(pool)).montarAvancado("Servidor BD");

        Console.subtitulo("Percorrendo tudo com temProximo()/proximo():");
        ComponenteIterator it = servidor.criarIterator();
        int posicao = 1;
        while (it.temProximo()) {
            Console.info(posicao++ + ". " + it.proximo());
        }

        Console.subtitulo("Somente as memórias (IteradorPorTipo):");
        ComponenteIterator memorias = servidor.criarIterator(TipoComponente.MEMORIA);
        while (memorias.temProximo()) {
            Console.info("- " + memorias.proximo());
        }

        Console.subtitulo("Também funciona em for-each, pois Computador é Iterable:");
        for (ComponenteInstalado item : servidor) {
            if (item.getTipo() == TipoComponente.ARMAZENAMENTO) {
                Console.info("Disco: " + item.getComponente().getDescricao());
            }
        }
        Console.info("Custo total (calculado internamente com o iterador): "
                + Computador.formatarMoeda(servidor.calcularCustoTotal()));
    }

    // ------------------------------------------------------------------ 6. Workstation
    public void workstation() {
        Console.titulo("6. DESAFIO - nova família Workstation (sem alterar as fábricas existentes)");
        ComponenteFlyweightFactory pool = new ComponenteFlyweightFactory();
        MontadorComputador montador = new MontadorComputador(new FabricaWorkstation(pool));

        Console.subtitulo("Configuração 1 - Workstation Engenharia (receita padrão):");
        Computador engenharia = montador.montarPadrao("Workstation Engenharia CAD");
        System.out.println(engenharia.getFichaTecnica());

        Console.subtitulo("Configuração 2 - Workstation Edição de Vídeo 8K (receita avançada):");
        Computador video = montador.montarAvancado("Workstation Edição de Vídeo 8K");
        System.out.println(video.getFichaTecnica());

        Console.subtitulo("Configuração 3 - Workstation Render 3D (clone da 2 com GPU topo de linha):");
        Computador render = video.clonar()
                .renomear("Workstation Render 3D")
                .substituirComponente(pool.placaDeVideo("NVIDIA", "RTX 6000 Ada Generation", 46990.00, 48, false));
        System.out.println(render.getFichaTecnica());

        Console.info("Arquivos alterados para criar esta família: apenas FabricaWorkstation (nova)");
        Console.info("e o menu/demonstração. Gamer, Escritório, Servidor, Builder e Computador: intactos.");
    }

    // ------------------------------------------------------------------ 7. Antes x depois
    public void semPadroes() {
        Console.titulo("7. COMO SERIA SEM OS PADRÕES (anti-exemplos do pacote 'antes')");

        Console.subtitulo("Sem Builder: construtor com 10 parâmetros e vários null");
        Console.info("new ComputadorSemPadroes(\"PC\", cpu, mem, mem, null, null, ssd, null, gpu, so)");
        Console.info("-> Qual null é qual? Trocar a ordem de dois discos compila sem erro.");

        Console.subtitulo("Sem Abstract Factory: nada impede misturar famílias");
        ComputadorSemPadroes gamer = LojaSemPadroes.montar("gamer", "Gamer");
        ComputadorSemPadroes escritorio = LojaSemPadroes.montar("escritorio", "Escritório");
        ComputadorSemPadroes frankenstein = new ComputadorSemPadroes("Frankenstein", gamer.processador,
                escritorio.memorias.get(0), null, null, null, gamer.discos.get(0), null,
                gamer.placaDeVideo, gamer.sistemaOperacional);
        Console.info("Montado SEM erro: " + frankenstein.processador.getModelo() + " ("
                + frankenstein.processador.getMemoriaSuportada().getDescricao() + ") com memória "
                + frankenstein.memorias.get(0).getTipoMemoria().getDescricao() + "  <- não ligaria!");
        Console.info("E para criar 'servidor' ou 'workstation' é preciso editar o switch de LojaSemPadroes.");

        Console.subtitulo("Sem Prototype: cópia manual com bug de lista compartilhada");
        ComputadorSemPadroes copia = gamer.copiar();
        copia.memorias.add(copia.memorias.get(0));
        Console.info("Adicionei um pente na CÓPIA. Pentes no ORIGINAL: " + gamer.memorias.size()
                + "  <- o original foi alterado sem querer!");

        Console.subtitulo("Sem Iterator: o cliente conhece cada lista interna");
        Console.info("for (Memoria m : pc.memorias) ...; for (Armazenamento d : pc.discos) ...; pc.placaDeVideo ...");
        Console.info("Se a estrutura mudar (ex.: para um Map por slot), todos os clientes quebram.");

        Console.subtitulo("Sem Flyweight: veja a demonstração 4 (1000 objetos contra 5).");
    }

    // ------------------------------------------------------------------ auxiliares
    private static ComponenteInstalado primeiro(Computador pc, TipoComponente tipo) {
        return pc.criarIterator(tipo).proximo();
    }

    private static ComponenteInstalado segundo(Computador pc, TipoComponente tipo) {
        ComponenteIterator it = pc.criarIterator(tipo);
        it.proximo();
        return it.proximo();
    }
}
