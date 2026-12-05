package br.edu.ifto.montagem.modelo;

public class SistemaOperacional extends Componente {

    private final String edicao;

    public SistemaOperacional(String fabricante, String modelo, double preco, String edicao) {
        super(fabricante, modelo, preco);
        this.edicao = edicao;
    }

    @Override
    public TipoComponente getTipo() {
        return TipoComponente.SISTEMA_OPERACIONAL;
    }

    @Override
    public String getEspecificacao() {
        return "edição " + edicao;
    }

    public String getEdicao() {
        return edicao;
    }
}
