package br.edu.ifto.montagem.fabrica.workstation;

import br.edu.ifto.montagem.fabrica.FabricaComponentes;
import br.edu.ifto.montagem.flyweight.ComponenteFlyweightFactory;
import br.edu.ifto.montagem.modelo.Armazenamento;
import br.edu.ifto.montagem.modelo.Memoria;
import br.edu.ifto.montagem.modelo.PlacaDeVideo;
import br.edu.ifto.montagem.modelo.Processador;
import br.edu.ifto.montagem.modelo.SistemaOperacional;
import br.edu.ifto.montagem.modelo.TipoMemoria;

/**
 * DESAFIO ADICIONAL / MUDANÇA DE REQUISITO - nova família "Workstation".
 *
 * <p>Foi adicionada em um pacote próprio, apenas implementando
 * {@link FabricaComponentes}. Nenhuma fábrica existente, nem o Builder,
 * nem o Diretor, nem o Computador precisaram ser alterados
 * (princípio Aberto/Fechado garantido pelo Abstract Factory).</p>
 *
 * <p>Família pensada para CAD, renderização 3D e edição de vídeo:
 * muitos núcleos, memória ECC e GPU profissional.</p>
 */
public class FabricaWorkstation implements FabricaComponentes {

    private final ComponenteFlyweightFactory pool;

    public FabricaWorkstation(ComponenteFlyweightFactory pool) {
        this.pool = pool;
    }

    @Override
    public String getCategoria() {
        return "Workstation";
    }

    @Override
    public Processador criarProcessador() {
        return pool.processador("AMD", "Ryzen Threadripper 7960X", 9999.00, 24, 4.2, TipoMemoria.DDR5_ECC);
    }

    @Override
    public Memoria criarMemoria() {
        return pool.memoria("Kingston", "Server Premier 32GB DDR5 ECC RDIMM", 1390.00, 32, TipoMemoria.DDR5_ECC, 5600);
    }

    @Override
    public Armazenamento criarArmazenamento() {
        return pool.armazenamento("Samsung", "990 Pro 2TB", 1299.00, 2000, "SSD NVMe Gen4");
    }

    @Override
    public Armazenamento criarArmazenamentoSecundario() {
        return pool.armazenamento("Crucial", "T705 4TB", 3499.00, 4000, "SSD NVMe Gen5");
    }

    @Override
    public PlacaDeVideo criarPlacaDeVideo() {
        return pool.placaDeVideo("NVIDIA", "RTX 4000 Ada Generation", 9800.00, 20, false);
    }

    @Override
    public SistemaOperacional criarSistemaOperacional() {
        return pool.sistemaOperacional("Microsoft", "Windows 11", 2499.00, "Pro for Workstations");
    }
}
