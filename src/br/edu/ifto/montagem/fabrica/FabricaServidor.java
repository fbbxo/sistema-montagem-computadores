package br.edu.ifto.montagem.fabrica;

import br.edu.ifto.montagem.flyweight.ComponenteFlyweightFactory;
import br.edu.ifto.montagem.modelo.Armazenamento;
import br.edu.ifto.montagem.modelo.Memoria;
import br.edu.ifto.montagem.modelo.PlacaDeVideo;
import br.edu.ifto.montagem.modelo.Processador;
import br.edu.ifto.montagem.modelo.SistemaOperacional;
import br.edu.ifto.montagem.modelo.TipoMemoria;

/** PADRÃO ABSTRACT FACTORY - fábrica concreta da família Servidor (memória ECC, Linux). */
public class FabricaServidor implements FabricaComponentes {

    private final ComponenteFlyweightFactory pool;

    public FabricaServidor(ComponenteFlyweightFactory pool) {
        this.pool = pool;
    }

    @Override
    public String getCategoria() {
        return "Servidor";
    }

    @Override
    public Processador criarProcessador() {
        return pool.processador("Intel", "Xeon Silver 4410Y", 4890.00, 12, 2.0, TipoMemoria.DDR5_ECC);
    }

    @Override
    public Memoria criarMemoria() {
        return pool.memoria("Samsung", "32GB DDR5 ECC RDIMM", 1290.00, 32, TipoMemoria.DDR5_ECC, 4800);
    }

    @Override
    public Armazenamento criarArmazenamento() {
        return pool.armazenamento("Samsung", "PM9A3 960GB", 1590.00, 960, "SSD NVMe Enterprise");
    }

    @Override
    public Armazenamento criarArmazenamentoSecundario() {
        return pool.armazenamento("Seagate", "Exos 7E10 4TB", 1390.00, 4000, "HD SAS 7200rpm");
    }

    @Override
    public PlacaDeVideo criarPlacaDeVideo() {
        return pool.placaDeVideo("ASPEED", "AST2600 (BMC)", 0.00, 0, true);
    }

    @Override
    public SistemaOperacional criarSistemaOperacional() {
        return pool.sistemaOperacional("Canonical", "Ubuntu Server 24.04 LTS", 0.00, "Server");
    }
}
