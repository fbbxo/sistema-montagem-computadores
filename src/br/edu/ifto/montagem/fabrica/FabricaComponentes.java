package br.edu.ifto.montagem.fabrica;

import br.edu.ifto.montagem.modelo.Armazenamento;
import br.edu.ifto.montagem.modelo.Memoria;
import br.edu.ifto.montagem.modelo.PlacaDeVideo;
import br.edu.ifto.montagem.modelo.Processador;
import br.edu.ifto.montagem.modelo.SistemaOperacional;

/**
 * PADRÃO ABSTRACT FACTORY - fábrica abstrata.
 *
 * <p>Cada implementação cria uma <b>família de componentes compatíveis</b>
 * entre si (ex.: processador DDR5 + memória DDR5). O cliente
 * (o {@code MontadorComputador}) só conhece esta interface, então nunca
 * mistura, por engano, peças de famílias diferentes.</p>
 *
 * <p>Para criar uma nova categoria basta escrever uma nova classe que
 * implemente esta interface - nenhuma fábrica existente é alterada
 * (princípio Aberto/Fechado). Veja {@code FabricaWorkstation}.</p>
 */
public interface FabricaComponentes {

    String getCategoria();

    Processador criarProcessador();

    Memoria criarMemoria();

    /** Disco principal, onde fica o sistema operacional. */
    Armazenamento criarArmazenamento();

    /** Disco extra usado nas configurações mais completas. */
    Armazenamento criarArmazenamentoSecundario();

    PlacaDeVideo criarPlacaDeVideo();

    SistemaOperacional criarSistemaOperacional();
}
