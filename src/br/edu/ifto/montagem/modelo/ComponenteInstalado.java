package br.edu.ifto.montagem.modelo;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Um componente instalado em um computador específico.
 *
 * <p>Separa o <b>estado intrínseco</b> (o {@link Componente}, compartilhado
 * pelo Flyweight entre milhares de máquinas) do <b>estado extrínseco</b>
 * (o slot onde a peça está encaixada, que é próprio de cada máquina).</p>
 */
public final class ComponenteInstalado {

    private final Componente componente;
    private final String slot;

    public ComponenteInstalado(Componente componente, String slot) {
        this.componente = Objects.requireNonNull(componente);
        this.slot = Objects.requireNonNull(slot);
    }

    public Componente getComponente() {
        return componente;
    }

    public String getSlot() {
        return slot;
    }

    public TipoComponente getTipo() {
        return componente.getTipo();
    }

    public BigDecimal getPreco() {
        return componente.getPreco();
    }

    @Override
    public String toString() {
        return "[" + slot + "] " + componente.getDescricao();
    }
}
