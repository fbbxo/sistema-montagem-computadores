package br.edu.ifto.montagem.modelo;

public class Armazenamento extends Componente {

    private final int capacidadeGb;
    private final String tecnologia;

    public Armazenamento(String fabricante, String modelo, double preco,
                         int capacidadeGb, String tecnologia) {
        super(fabricante, modelo, preco);
        this.capacidadeGb = capacidadeGb;
        this.tecnologia = tecnologia;
    }

    @Override
    public TipoComponente getTipo() {
        return TipoComponente.ARMAZENAMENTO;
    }

    @Override
    public String getEspecificacao() {
        String capacidade = capacidadeGb >= 1000
                ? (capacidadeGb / 1000) + " TB"
                : capacidadeGb + " GB";
        return tecnologia + " " + capacidade;
    }

    public int getCapacidadeGb() {
        return capacidadeGb;
    }

    public String getTecnologia() {
        return tecnologia;
    }
}
