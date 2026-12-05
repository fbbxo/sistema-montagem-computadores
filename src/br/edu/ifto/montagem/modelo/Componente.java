package br.edu.ifto.montagem.modelo;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Peça de hardware/software de um computador.
 *
 * <p>Todos os componentes são <b>imutáveis</b>: depois de criados, não mudam.
 * Isso é o que permite compartilhá-los entre vários computadores
 * (padrão Flyweight) e clonar configurações sem cópia profunda (padrão Prototype).
 * Os dados guardados aqui são o <i>estado intrínseco</i> do flyweight.</p>
 */
public abstract class Componente {

    private final String fabricante;
    private final String modelo;
    private final BigDecimal preco;

    protected Componente(String fabricante, String modelo, double preco) {
        this.fabricante = Objects.requireNonNull(fabricante);
        this.modelo = Objects.requireNonNull(modelo);
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
        this.preco = BigDecimal.valueOf(preco);
    }

    public abstract TipoComponente getTipo();

    /** Detalhes técnicos específicos de cada tipo (núcleos, GB, etc.). */
    public abstract String getEspecificacao();

    public String getFabricante() {
        return fabricante;
    }

    public String getModelo() {
        return modelo;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public String getDescricao() {
        return fabricante + " " + modelo + " (" + getEspecificacao() + ")";
    }

    @Override
    public String toString() {
        return getDescricao();
    }
}
