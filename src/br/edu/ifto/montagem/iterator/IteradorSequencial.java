package br.edu.ifto.montagem.iterator;

import br.edu.ifto.montagem.modelo.ComponenteInstalado;
import br.edu.ifto.montagem.modelo.TipoComponente;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * PADRÃO ITERATOR - iterador concreto que percorre todos os componentes.
 *
 * <p>Sabe navegar na estrutura interna do computador
 * (um mapa "tipo -> lista de componentes"), percorrendo os tipos na ordem
 * do enum e, dentro de cada tipo, a lista na ordem de instalação.
 * Esse conhecimento fica encapsulado aqui e não vaza para o cliente.</p>
 */
public class IteradorSequencial implements ComponenteIterator {

    private final Map<TipoComponente, List<ComponenteInstalado>> estrutura;
    private final TipoComponente[] tipos = TipoComponente.values();
    private int indiceTipo = 0;
    private int indiceNaLista = 0;

    public IteradorSequencial(Map<TipoComponente, List<ComponenteInstalado>> estrutura) {
        this.estrutura = estrutura;
        avancarParaProximoDisponivel();
    }

    @Override
    public boolean temProximo() {
        return indiceTipo < tipos.length;
    }

    @Override
    public ComponenteInstalado proximo() {
        if (!temProximo()) {
            throw new NoSuchElementException("Não há mais componentes");
        }
        ComponenteInstalado atual = listaAtual().get(indiceNaLista++);
        avancarParaProximoDisponivel();
        return atual;
    }

    /** Pula tipos sem componentes e listas já consumidas. */
    private void avancarParaProximoDisponivel() {
        while (indiceTipo < tipos.length && indiceNaLista >= listaAtual().size()) {
            indiceTipo++;
            indiceNaLista = 0;
        }
    }

    private List<ComponenteInstalado> listaAtual() {
        return estrutura.getOrDefault(tipos[indiceTipo], List.of());
    }
}
