package br.edu.ifto.montagem.modelo;

public class PlacaDeVideo extends Componente {

    private final int memoriaGb;
    private final boolean integrada;

    public PlacaDeVideo(String fabricante, String modelo, double preco,
                        int memoriaGb, boolean integrada) {
        super(fabricante, modelo, preco);
        this.memoriaGb = memoriaGb;
        this.integrada = integrada;
    }

    @Override
    public TipoComponente getTipo() {
        return TipoComponente.PLACA_DE_VIDEO;
    }

    @Override
    public String getEspecificacao() {
        return integrada ? "vídeo integrado, memória compartilhada" : memoriaGb + " GB de VRAM dedicada";
    }

    public int getMemoriaGb() {
        return memoriaGb;
    }

    public boolean isIntegrada() {
        return integrada;
    }
}
