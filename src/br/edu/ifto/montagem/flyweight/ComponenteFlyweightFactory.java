package br.edu.ifto.montagem.flyweight;

import br.edu.ifto.montagem.modelo.Armazenamento;
import br.edu.ifto.montagem.modelo.Componente;
import br.edu.ifto.montagem.modelo.Memoria;
import br.edu.ifto.montagem.modelo.PlacaDeVideo;
import br.edu.ifto.montagem.modelo.Processador;
import br.edu.ifto.montagem.modelo.SistemaOperacional;
import br.edu.ifto.montagem.modelo.TipoMemoria;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * PADRÃO FLYWEIGHT - fábrica (pool) de componentes compartilhados.
 *
 * <p><b>Problema:</b> uma loja ou um laboratório monta centenas de máquinas
 * com as mesmas peças (o mesmo i3, o mesmo pente de 8 GB...). Sem o padrão,
 * cada máquina criaria seus próprios objetos idênticos.</p>
 *
 * <p><b>Solução:</b> o modelo da peça (fabricante, modelo, preço, especificações)
 * é o <i>estado intrínseco</i> e fica num único objeto imutável, guardado aqui.
 * O que muda de máquina para máquina (o slot) é o <i>estado extrínseco</i> e
 * fica em {@code ComponenteInstalado}.</p>
 *
 * <p>A chave do cache é formada pelo tipo e por todos os atributos da peça:
 * peças idênticas sempre devolvem o mesmo objeto.</p>
 */
public class ComponenteFlyweightFactory {

    private final Map<String, Componente> cache = new LinkedHashMap<>();
    private int totalSolicitacoes = 0;

    public Processador processador(String fabricante, String modelo, double preco,
                                   int nucleos, double ghz, TipoMemoria memoriaSuportada) {
        return obter(Processador.class,
                () -> new Processador(fabricante, modelo, preco, nucleos, ghz, memoriaSuportada),
                fabricante, modelo, preco, nucleos, ghz, memoriaSuportada);
    }

    public Memoria memoria(String fabricante, String modelo, double preco,
                           int capacidadeGb, TipoMemoria tipo, int frequenciaMhz) {
        return obter(Memoria.class,
                () -> new Memoria(fabricante, modelo, preco, capacidadeGb, tipo, frequenciaMhz),
                fabricante, modelo, preco, capacidadeGb, tipo, frequenciaMhz);
    }

    public Armazenamento armazenamento(String fabricante, String modelo, double preco,
                                       int capacidadeGb, String tecnologia) {
        return obter(Armazenamento.class,
                () -> new Armazenamento(fabricante, modelo, preco, capacidadeGb, tecnologia),
                fabricante, modelo, preco, capacidadeGb, tecnologia);
    }

    public PlacaDeVideo placaDeVideo(String fabricante, String modelo, double preco,
                                     int memoriaGb, boolean integrada) {
        return obter(PlacaDeVideo.class,
                () -> new PlacaDeVideo(fabricante, modelo, preco, memoriaGb, integrada),
                fabricante, modelo, preco, memoriaGb, integrada);
    }

    public SistemaOperacional sistemaOperacional(String fabricante, String modelo, double preco, String edicao) {
        return obter(SistemaOperacional.class,
                () -> new SistemaOperacional(fabricante, modelo, preco, edicao),
                fabricante, modelo, preco, edicao);
    }

    /**
     * Devolve o objeto do cache ou cria (uma única vez) quando ainda não existe.
     *
     * <p>A chave contém TODO o estado intrínseco. Uma versão anterior usava só
     * "fabricante|modelo" e o "Windows 11 Pro" recebia o objeto do
     * "Windows 11 Home" - um flyweight só pode ser compartilhado quando é
     * realmente idêntico.</p>
     */
    private <T extends Componente> T obter(Class<T> classe, Supplier<T> criador, Object... estadoIntrinseco) {
        totalSolicitacoes++;
        String chave = classe.getSimpleName() + Arrays.toString(estadoIntrinseco);
        Componente componente = cache.computeIfAbsent(chave, k -> criador.get());
        return classe.cast(componente);
    }

    /** Quantos objetos de componente realmente existem na memória. */
    public int getTotalObjetosCriados() {
        return cache.size();
    }

    /** Quantas vezes algum componente foi pedido à fábrica. */
    public int getTotalSolicitacoes() {
        return totalSolicitacoes;
    }

    public Map<String, Componente> getObjetosCompartilhados() {
        return Collections.unmodifiableMap(cache);
    }

    public String getRelatorio() {
        return "Solicitações de componentes: " + totalSolicitacoes
                + " | Objetos realmente criados: " + cache.size()
                + " | Objetos evitados: " + (totalSolicitacoes - cache.size());
    }
}
