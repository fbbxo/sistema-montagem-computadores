package br.edu.ifto.montagem.iterator;

import br.edu.ifto.montagem.modelo.ComponenteInstalado;
import br.edu.ifto.montagem.modelo.TipoComponente;

import java.util.NoSuchElementException;

/**
 * PADRÃO ITERATOR - iterador concreto que devolve só os componentes de um tipo.
 *
 * <p>Ele reaproveita outro iterador (qualquer um) e filtra o resultado.
 * Assim, uma nova forma de percorrer os componentes foi criada
 * <b>sem alterar</b> a classe {@code Computador} nem os clientes.</p>
 */
public class IteradorPorTipo implements ComponenteIterator {

    private final ComponenteIterator base;
    private final TipoComponente tipo;
    private ComponenteInstalado proximoEncontrado;

    public IteradorPorTipo(ComponenteIterator base, TipoComponente tipo) {
        this.base = base;
        this.tipo = tipo;
        buscarProximo();
    }

    @Override
    public boolean temProximo() {
        return proximoEncontrado != null;
    }

    @Override
    public ComponenteInstalado proximo() {
        if (!temProximo()) {
            throw new NoSuchElementException("Não há mais componentes do tipo " + tipo.getRotulo());
        }
        ComponenteInstalado atual = proximoEncontrado;
        buscarProximo();
        return atual;
    }

    private void buscarProximo() {
        proximoEncontrado = null;
        while (base.temProximo()) {
            ComponenteInstalado candidato = base.proximo();
            if (candidato.getTipo() == tipo) {
                proximoEncontrado = candidato;
                return;
            }
        }
    }
}
