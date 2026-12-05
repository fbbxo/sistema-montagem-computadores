package br.edu.ifto.montagem.modelo;

import br.edu.ifto.montagem.iterator.ComponenteIterator;
import br.edu.ifto.montagem.iterator.IteradorPorTipo;
import br.edu.ifto.montagem.iterator.IteradorSequencial;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/**
 * Um computador montado.
 *
 * <ul>
 *   <li>É criado pelo {@code ComputadorBuilder} (padrão Builder).</li>
 *   <li>Guarda os componentes em um {@code EnumMap<TipoComponente, List<...>>}.
 *       Essa estrutura é privada: quem quiser percorrer os componentes usa
 *       {@link #criarIterator()} (padrão Iterator).</li>
 * </ul>
 */
public class Computador implements Iterable<ComponenteInstalado> {

    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    private String nome;
    private final String categoria;
    private final Map<TipoComponente, List<ComponenteInstalado>> componentes = new EnumMap<>(TipoComponente.class);

    /**
     * Prefira criar computadores pelo {@code ComputadorBuilder}, que valida a configuração.
     */
    public Computador(String nome, String categoria, List<ComponenteInstalado> instalados) {
        this.nome = Objects.requireNonNull(nome);
        this.categoria = Objects.requireNonNull(categoria);
        for (ComponenteInstalado item : instalados) {
            instalar(item);
        }
    }

    private void instalar(ComponenteInstalado item) {
        componentes.computeIfAbsent(item.getTipo(), t -> new ArrayList<>()).add(item);
    }

    // ------------------------------------------------------------------ Iterator

    /** Iterador que percorre todos os componentes instalados. */
    public ComponenteIterator criarIterator() {
        return new IteradorSequencial(componentes);
    }

    /** Iterador que percorre apenas os componentes de um tipo. */
    public ComponenteIterator criarIterator(TipoComponente tipo) {
        return new IteradorPorTipo(criarIterator(), tipo);
    }

    /** Permite usar {@code for (ComponenteInstalado c : computador)}. */
    @Override
    public ComponenteIterator iterator() {
        return criarIterator();
    }

    // ------------------------------------------------------------------ Consultas

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    /** Custo estimado: soma o preço de cada componente, percorrendo com o Iterator. */
    public BigDecimal calcularCustoTotal() {
        BigDecimal total = BigDecimal.ZERO;
        ComponenteIterator it = criarIterator();
        while (it.temProximo()) {
            total = total.add(it.proximo().getPreco());
        }
        return total;
    }

    public int getMemoriaTotalGb() {
        int total = 0;
        ComponenteIterator it = criarIterator(TipoComponente.MEMORIA);
        while (it.temProximo()) {
            total += ((Memoria) it.proximo().getComponente()).getCapacidadeGb();
        }
        return total;
    }

    public int quantidadeDeComponentes() {
        int quantidade = 0;
        for (ComponenteInstalado ignorado : this) {
            quantidade++;
        }
        return quantidade;
    }

    /** Descrição completa da configuração, com o custo estimado. */
    public String getFichaTecnica() {
        StringBuilder sb = new StringBuilder();
        sb.append("+------------------------------------------------------------------------\n");
        sb.append("| ").append(nome).append("  [").append(categoria).append("]\n");
        sb.append("+------------------------------------------------------------------------\n");
        for (ComponenteInstalado item : this) {
            sb.append(String.format("| %-20s %-14s %s  -  %s%n",
                    item.getTipo().getRotulo(),
                    item.getSlot(),
                    item.getComponente().getDescricao(),
                    formatarMoeda(item.getPreco())));
        }
        sb.append("+------------------------------------------------------------------------\n");
        sb.append("| Memória total: ").append(getMemoriaTotalGb()).append(" GB")
          .append("   |   Componentes: ").append(quantidadeDeComponentes()).append('\n');
        sb.append("| CUSTO ESTIMADO: ").append(formatarMoeda(calcularCustoTotal())).append('\n');
        sb.append("+------------------------------------------------------------------------");
        return sb.toString();
    }

    public static String formatarMoeda(BigDecimal valor) {
        return MOEDA.format(valor);
    }

    @Override
    public String toString() {
        return nome + " [" + categoria + "] - " + formatarMoeda(calcularCustoTotal());
    }
}
