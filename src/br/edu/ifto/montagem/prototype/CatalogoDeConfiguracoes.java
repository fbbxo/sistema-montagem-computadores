package br.edu.ifto.montagem.prototype;

import br.edu.ifto.montagem.modelo.Computador;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * PADRÃO PROTOTYPE - registro de protótipos.
 *
 * <p>Guarda configurações-modelo ("Gamer de vitrine", "PC do laboratório"...).
 * Quem pede uma configuração recebe sempre um <b>clone</b>, que pode ser
 * alterado à vontade sem estragar o modelo guardado no catálogo.</p>
 */
public class CatalogoDeConfiguracoes {

    private final Map<String, Computador> prototipos = new LinkedHashMap<>();

    public void registrar(String chave, Computador prototipo) {
        prototipos.put(chave, prototipo);
    }

    public Computador obterCopia(String chave) {
        Computador prototipo = prototipos.get(chave);
        if (prototipo == null) {
            throw new IllegalArgumentException("Configuração não encontrada no catálogo: " + chave);
        }
        return prototipo.clonar();
    }

    public Set<String> getChaves() {
        return Collections.unmodifiableSet(prototipos.keySet());
    }
}
