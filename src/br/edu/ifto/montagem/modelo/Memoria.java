package br.edu.ifto.montagem.modelo;

/** Um pente de memória RAM. */
public class Memoria extends Componente {

    private final int capacidadeGb;
    private final TipoMemoria tipo;
    private final int frequenciaMhz;

    public Memoria(String fabricante, String modelo, double preco,
                   int capacidadeGb, TipoMemoria tipo, int frequenciaMhz) {
        super(fabricante, modelo, preco);
        this.capacidadeGb = capacidadeGb;
        this.tipo = tipo;
        this.frequenciaMhz = frequenciaMhz;
    }

    @Override
    public TipoComponente getTipo() {
        return TipoComponente.MEMORIA;
    }

    @Override
    public String getEspecificacao() {
        return capacidadeGb + " GB " + tipo.getDescricao() + " " + frequenciaMhz + " MHz";
    }

    public int getCapacidadeGb() {
        return capacidadeGb;
    }

    public TipoMemoria getTipoMemoria() {
        return tipo;
    }

    public int getFrequenciaMhz() {
        return frequenciaMhz;
    }
}
