package br.edu.ifto.montagem.fabrica;

import br.edu.ifto.montagem.flyweight.ComponenteFlyweightFactory;
import br.edu.ifto.montagem.modelo.Armazenamento;
import br.edu.ifto.montagem.modelo.Memoria;
import br.edu.ifto.montagem.modelo.PlacaDeVideo;
import br.edu.ifto.montagem.modelo.Processador;
import br.edu.ifto.montagem.modelo.SistemaOperacional;
import br.edu.ifto.montagem.modelo.TipoMemoria;

/** PADRÃO ABSTRACT FACTORY - fábrica concreta da família Gamer (plataforma DDR5). */
public class FabricaGamer implements FabricaComponentes {

    private final ComponenteFlyweightFactory pool;

    public FabricaGamer(ComponenteFlyweightFactory pool) {
        this.pool = pool;
    }

    @Override
    public String getCategoria() {
        return "Gamer";
    }

    @Override
    public Processador criarProcessador() {
        return pool.processador("AMD", "Ryzen 7 7800X3D", 2399.00, 8, 4.2, TipoMemoria.DDR5);
    }

    @Override
    public Memoria criarMemoria() {
        return pool.memoria("Kingston", "Fury Beast 16GB DDR5", 449.90, 16, TipoMemoria.DDR5, 6000);
    }

    @Override
    public Armazenamento criarArmazenamento() {
        return pool.armazenamento("Samsung", "990 Pro 1TB", 699.90, 1000, "SSD NVMe Gen4");
    }

    @Override
    public Armazenamento criarArmazenamentoSecundario() {
        return pool.armazenamento("Kingston", "NV3 2TB", 799.90, 2000, "SSD NVMe Gen4");
    }

    @Override
    public PlacaDeVideo criarPlacaDeVideo() {
        return pool.placaDeVideo("NVIDIA", "GeForce RTX 4070 Super", 4299.00, 12, false);
    }

    @Override
    public SistemaOperacional criarSistemaOperacional() {
        return pool.sistemaOperacional("Microsoft", "Windows 11", 899.00, "Home");
    }
}
