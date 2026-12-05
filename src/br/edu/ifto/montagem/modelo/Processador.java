package br.edu.ifto.montagem.modelo;

public class Processador extends Componente {

    private final int nucleos;
    private final double frequenciaGhz;
    private final TipoMemoria memoriaSuportada;

    public Processador(String fabricante, String modelo, double preco,
                       int nucleos, double frequenciaGhz, TipoMemoria memoriaSuportada) {
        super(fabricante, modelo, preco);
        this.nucleos = nucleos;
        this.frequenciaGhz = frequenciaGhz;
        this.memoriaSuportada = memoriaSuportada;
    }

    @Override
    public TipoComponente getTipo() {
        return TipoComponente.PROCESSADOR;
    }

    @Override
    public String getEspecificacao() {
        return nucleos + " núcleos, " + frequenciaGhz + " GHz, suporta " + memoriaSuportada.getDescricao();
    }

    public int getNucleos() {
        return nucleos;
    }

    public double getFrequenciaGhz() {
        return frequenciaGhz;
    }

    public TipoMemoria getMemoriaSuportada() {
        return memoriaSuportada;
    }
}
