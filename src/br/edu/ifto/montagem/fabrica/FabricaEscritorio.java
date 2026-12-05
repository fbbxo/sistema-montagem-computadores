package br.edu.ifto.montagem.fabrica;

import br.edu.ifto.montagem.flyweight.ComponenteFlyweightFactory;
import br.edu.ifto.montagem.modelo.Armazenamento;
import br.edu.ifto.montagem.modelo.Memoria;
import br.edu.ifto.montagem.modelo.PlacaDeVideo;
import br.edu.ifto.montagem.modelo.Processador;
import br.edu.ifto.montagem.modelo.SistemaOperacional;
import br.edu.ifto.montagem.modelo.TipoMemoria;

/** PADRÃO ABSTRACT FACTORY - fábrica concreta da família Escritório (plataforma DDR4, baixo custo). */
public class FabricaEscritorio implements FabricaComponentes {

    private final ComponenteFlyweightFactory pool;

    public FabricaEscritorio(ComponenteFlyweightFactory pool) {
        this.pool = pool;
    }

    @Override
    public String getCategoria() {
        return "Escritório";
    }

    @Override
    public Processador criarProcessador() {
        return pool.processador("Intel", "Core i3-13100", 749.90, 4, 3.4, TipoMemoria.DDR4);
    }

    @Override
    public Memoria criarMemoria() {
        return pool.memoria("Crucial", "Basics 8GB DDR4", 159.90, 8, TipoMemoria.DDR4, 3200);
    }

    @Override
    public Armazenamento criarArmazenamento() {
        return pool.armazenamento("Kingston", "A400 480GB", 219.90, 480, "SSD SATA");
    }

    @Override
    public Armazenamento criarArmazenamentoSecundario() {
        return pool.armazenamento("Seagate", "BarraCuda 1TB", 289.90, 1000, "HD SATA 7200rpm");
    }

    @Override
    public PlacaDeVideo criarPlacaDeVideo() {
        return pool.placaDeVideo("Intel", "UHD Graphics 730", 0.00, 0, true);
    }

    @Override
    public SistemaOperacional criarSistemaOperacional() {
        return pool.sistemaOperacional("Microsoft", "Windows 11", 1299.00, "Pro");
    }
}
