package br.edu.ifto.montagem.builder;

import br.edu.ifto.montagem.modelo.Armazenamento;
import br.edu.ifto.montagem.modelo.ComponenteInstalado;
import br.edu.ifto.montagem.modelo.Computador;
import br.edu.ifto.montagem.modelo.Memoria;
import br.edu.ifto.montagem.modelo.PlacaDeVideo;
import br.edu.ifto.montagem.modelo.Processador;
import br.edu.ifto.montagem.modelo.SistemaOperacional;

import java.util.ArrayList;
import java.util.List;

/**
 * PADRÃO BUILDER - monta um {@link Computador} passo a passo.
 *
 * <p><b>Problema:</b> um computador tem muitas partes, algumas repetidas
 * (vários pentes, vários discos) e regras de compatibilidade. Um construtor
 * com 8 ou 10 parâmetros ("construtor telescópico") é difícil de ler e de usar.</p>
 *
 * <p><b>Solução:</b> cada passo tem um método com nome claro, os passos podem
 * ser chamados em qualquer ordem e a validação acontece uma única vez,
 * em {@link #construir()}. O Builder também decide os slots (estado
 * extrínseco do Flyweight) onde cada peça é encaixada.</p>
 */
public class ComputadorBuilder {

    private String nome = "Computador personalizado";
    private String categoria = "Personalizado";
    private Processador processador;
    private final List<Memoria> memorias = new ArrayList<>();
    private final List<Armazenamento> armazenamentos = new ArrayList<>();
    private PlacaDeVideo placaDeVideo;
    private SistemaOperacional sistemaOperacional;

    public static ComputadorBuilder novo() {
        return new ComputadorBuilder();
    }

    public ComputadorBuilder nome(String nome) {
        this.nome = nome;
        return this;
    }

    public ComputadorBuilder categoria(String categoria) {
        this.categoria = categoria;
        return this;
    }

    public ComputadorBuilder processador(Processador processador) {
        this.processador = processador;
        return this;
    }

    /** Adiciona um único pente de memória. */
    public ComputadorBuilder memoria(Memoria pente) {
        return memoria(pente, 1);
    }

    /** Adiciona vários pentes iguais (o mesmo objeto flyweight em slots diferentes). */
    public ComputadorBuilder memoria(Memoria pente, int quantidadeDePentes) {
        if (quantidadeDePentes < 1) {
            throw new ConfiguracaoInvalidaException("A quantidade de pentes deve ser pelo menos 1");
        }
        for (int i = 0; i < quantidadeDePentes; i++) {
            memorias.add(pente);
        }
        return this;
    }

    public ComputadorBuilder armazenamento(Armazenamento disco) {
        armazenamentos.add(disco);
        return this;
    }

    public ComputadorBuilder placaDeVideo(PlacaDeVideo placaDeVideo) {
        this.placaDeVideo = placaDeVideo;
        return this;
    }

    public ComputadorBuilder sistemaOperacional(SistemaOperacional sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
        return this;
    }

    /** Último passo: valida e entrega o produto pronto. */
    public Computador construir() {
        validar();

        List<ComponenteInstalado> instalados = new ArrayList<>();
        instalados.add(new ComponenteInstalado(processador, "SOQUETE_CPU"));
        for (int i = 0; i < memorias.size(); i++) {
            instalados.add(new ComponenteInstalado(memorias.get(i), "DIMM_" + (i + 1)));
        }
        for (int i = 0; i < armazenamentos.size(); i++) {
            instalados.add(new ComponenteInstalado(armazenamentos.get(i), "DISCO_" + (i + 1)));
        }
        instalados.add(new ComponenteInstalado(placaDeVideo, placaDeVideo.isIntegrada() ? "ONBOARD" : "PCIe_x16"));
        instalados.add(new ComponenteInstalado(sistemaOperacional, "DISCO_1/BOOT"));

        return new Computador(nome, categoria, instalados);
    }

    private void validar() {
        List<String> faltando = new ArrayList<>();
        if (processador == null) faltando.add("processador");
        if (memorias.isEmpty()) faltando.add("memória");
        if (armazenamentos.isEmpty()) faltando.add("armazenamento");
        if (placaDeVideo == null) faltando.add("placa de vídeo");
        if (sistemaOperacional == null) faltando.add("sistema operacional");
        if (!faltando.isEmpty()) {
            throw new ConfiguracaoInvalidaException("Configuração incompleta, falta: " + String.join(", ", faltando));
        }

        for (Memoria pente : memorias) {
            if (pente.getTipoMemoria() != processador.getMemoriaSuportada()) {
                throw new ConfiguracaoInvalidaException(String.format(
                        "Incompatível: o processador %s suporta %s, mas o pente %s é %s",
                        processador.getModelo(), processador.getMemoriaSuportada().getDescricao(),
                        pente.getModelo(), pente.getTipoMemoria().getDescricao()));
            }
        }
    }
}
