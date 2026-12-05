package br.edu.ifto.montagem.iterator;

import br.edu.ifto.montagem.modelo.ComponenteInstalado;

import java.util.Iterator;

/**
 * PADRÃO ITERATOR - interface do iterador de componentes.
 *
 * <p>O cliente percorre os componentes de um computador apenas com
 * {@link #temProximo()} e {@link #proximo()}, sem saber que internamente
 * eles ficam em um {@code EnumMap} de listas.</p>
 *
 * <p>Também estende {@link Iterator} do Java para que o computador possa
 * ser usado diretamente em um laço {@code for-each}.</p>
 */
public interface ComponenteIterator extends Iterator<ComponenteInstalado> {

    boolean temProximo();

    ComponenteInstalado proximo();

    @Override
    default boolean hasNext() {
        return temProximo();
    }

    @Override
    default ComponenteInstalado next() {
        return proximo();
    }
}
