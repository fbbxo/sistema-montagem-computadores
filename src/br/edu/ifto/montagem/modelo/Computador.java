package br.edu.ifto.montagem.modelo;

import br.edu.ifto.montagem.iterator.ComponenteIterator;
import br.edu.ifto.montagem.iterator.IteradorPorTipo;
import br.edu.ifto.montagem.iterator.IteradorSequencial;
import br.edu.ifto.montagem.prototype.ConfiguracaoPrototype;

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
 *   <li>Pode ser copiado com {@link #clonar()} e depois ajustado
 *       (padrão Prototype).</li>
 * </ul>
 */
public class Computador implements Iterable<ComponenteInstalado>, ConfiguracaoPrototype {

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

    // ------------------------------------------------------------------ Prototype

    /**
     * Cria uma cópia independente desta configuração.
     *
     * <p>As <b>listas</b> internas são novas (alterar o clone não altera o
     * original), mas os objetos {@link Componente} são os mesmos: como são
     * imutáveis e compartilhados pelo Flyweight, não há motivo para copiá-los.
     * Por isso o clone é barato.</p>
     */
    @Override
    public Computador clonar() {
        List<ComponenteInstalado> copia = new ArrayList<>();
        for (ComponenteInstalado item : this) {
            copia.add(item);
        }
        return new Computador(nome + " (cópia)", categoria, copia);
    }

    /** Muda o nome (útil depois de clonar). */
    public Computador renomear(String novoNome) {
        this.nome = Objects.requireNonNull(novoNome);
        return this;
    }

    /**
     * Troca todas as peças do mesmo tipo da nova peça, mantendo os slots.
     * Ex.: trocar a placa de vídeo, ou trocar todos os pentes de memória.
     */
    public Computador substituirComponente(Componente novo) {
        TipoComponente tipo = novo.getTipo();
        List<ComponenteInstalado> atuais = componentes.get(tipo);
        if (atuais == null || atuais.isEmpty()) {
            throw new ConfiguracaoInvalidaException("Não há " + tipo.getRotulo() + " para substituir");
        }
        verificarCompatibilidade(novo);

        List<ComponenteInstalado> novos = new ArrayList<>();
        for (ComponenteInstalado antigo : atuais) {
            novos.add(new ComponenteInstalado(novo, slotPara(novo, antigo.getSlot())));
        }
        componentes.put(tipo, novos);
        return this;
    }

    /** Adiciona mais um disco à configuração (no próximo slot livre). */
    public Computador adicionarArmazenamento(Armazenamento disco) {
        int proximo = componentes.getOrDefault(TipoComponente.ARMAZENAMENTO, List.of()).size() + 1;
        instalar(new ComponenteInstalado(disco, "DISCO_" + proximo));
        return this;
    }

    private void verificarCompatibilidade(Componente novo) {
        if (novo instanceof Memoria) {
            RegrasDeCompatibilidade.verificarMemoria(getProcessador(), (Memoria) novo);
        } else if (novo instanceof Processador) {
            ComponenteIterator pentes = criarIterator(TipoComponente.MEMORIA);
            while (pentes.temProximo()) {
                RegrasDeCompatibilidade.verificarMemoria((Processador) novo, (Memoria) pentes.proximo().getComponente());
            }
        }
    }

    private static String slotPara(Componente novo, String slotAtual) {
        if (novo instanceof PlacaDeVideo) {
            return ((PlacaDeVideo) novo).isIntegrada() ? "ONBOARD" : "PCIe_x16";
        }
        return slotAtual;
    }

    private Processador getProcessador() {
        return (Processador) componentes.get(TipoComponente.PROCESSADOR).get(0).getComponente();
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
