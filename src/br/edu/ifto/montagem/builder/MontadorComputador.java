package br.edu.ifto.montagem.builder;

import br.edu.ifto.montagem.fabrica.FabricaComponentes;
import br.edu.ifto.montagem.modelo.Computador;

/**
 * PADRÃO BUILDER - Diretor.
 *
 * <p>Guarda as "receitas" de montagem (quais passos, em que quantidade).
 * As peças vêm de uma {@link FabricaComponentes} (Abstract Factory), então a
 * mesma receita produz um Gamer, um Escritório, um Servidor ou qualquer
 * família nova, sempre com peças compatíveis.</p>
 */
public class MontadorComputador {

    private final FabricaComponentes fabrica;

    public MontadorComputador(FabricaComponentes fabrica) {
        this.fabrica = fabrica;
    }

    /** Receita de entrada: 2 pentes de memória e 1 disco. */
    public Computador montarPadrao(String nome) {
        return ComputadorBuilder.novo()
                .nome(nome)
                .categoria(fabrica.getCategoria())
                .processador(fabrica.criarProcessador())
                .memoria(fabrica.criarMemoria(), 2)
                .armazenamento(fabrica.criarArmazenamento())
                .placaDeVideo(fabrica.criarPlacaDeVideo())
                .sistemaOperacional(fabrica.criarSistemaOperacional())
                .construir();
    }

    /** Receita reforçada: 4 pentes de memória e 2 discos. */
    public Computador montarAvancado(String nome) {
        return ComputadorBuilder.novo()
                .nome(nome)
                .categoria(fabrica.getCategoria())
                .processador(fabrica.criarProcessador())
                .memoria(fabrica.criarMemoria(), 4)
                .armazenamento(fabrica.criarArmazenamento())
                .armazenamento(fabrica.criarArmazenamentoSecundario())
                .placaDeVideo(fabrica.criarPlacaDeVideo())
                .sistemaOperacional(fabrica.criarSistemaOperacional())
                .construir();
    }
}
