package br.edu.ifto.montagem.antes;

import br.edu.ifto.montagem.modelo.Armazenamento;
import br.edu.ifto.montagem.modelo.Memoria;
import br.edu.ifto.montagem.modelo.PlacaDeVideo;
import br.edu.ifto.montagem.modelo.Processador;
import br.edu.ifto.montagem.modelo.SistemaOperacional;

import java.util.ArrayList;
import java.util.List;

/**
 * ANTI-EXEMPLO (não usar!) - como o sistema ficaria SEM os padrões.
 * Existe apenas para comparação na apresentação.
 *
 * <ul>
 *   <li>Sem Builder: construtor telescópico com muitos parâmetros e {@code null}
 *       para o que não existe. Fácil trocar a ordem dos argumentos.</li>
 *   <li>Sem validação central: aceita peças incompatíveis.</li>
 *   <li>Sem Iterator: as listas são públicas, o cliente depende de que sejam
 *       {@code ArrayList} e precisa de um laço diferente para cada lista.</li>
 *   <li>Sem Prototype: para copiar, o cliente tem que conhecer cada campo.</li>
 * </ul>
 */
public class ComputadorSemPadroes {

    public String nome;
    public Processador processador;
    public List<Memoria> memorias = new ArrayList<>();
    public List<Armazenamento> discos = new ArrayList<>();
    public PlacaDeVideo placaDeVideo;
    public SistemaOperacional sistemaOperacional;

    /** Construtor telescópico: 10 parâmetros, vários podem ser null. */
    public ComputadorSemPadroes(String nome, Processador processador,
                                Memoria memoria1, Memoria memoria2, Memoria memoria3, Memoria memoria4,
                                Armazenamento disco1, Armazenamento disco2,
                                PlacaDeVideo placaDeVideo, SistemaOperacional sistemaOperacional) {
        this.nome = nome;
        this.processador = processador;
        if (memoria1 != null) memorias.add(memoria1);
        if (memoria2 != null) memorias.add(memoria2);
        if (memoria3 != null) memorias.add(memoria3);
        if (memoria4 != null) memorias.add(memoria4);
        if (disco1 != null) discos.add(disco1);
        if (disco2 != null) discos.add(disco2);
        this.placaDeVideo = placaDeVideo;
        this.sistemaOperacional = sistemaOperacional;
    }

    /** Cópia "na mão": se um campo novo for criado e esquecido aqui, a cópia sai errada. */
    public ComputadorSemPadroes copiar() {
        ComputadorSemPadroes c = new ComputadorSemPadroes(nome, processador,
                null, null, null, null, null, null, placaDeVideo, sistemaOperacional);
        c.memorias = memorias;   // BUG clássico: compartilha a MESMA lista com o original
        c.discos = new ArrayList<>(discos);
        return c;
    }
}
