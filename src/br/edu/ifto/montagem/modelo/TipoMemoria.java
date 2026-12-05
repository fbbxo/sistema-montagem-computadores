package br.edu.ifto.montagem.modelo;

/**
 * Padrão de memória RAM. Usado para verificar a compatibilidade
 * entre o processador (que suporta um tipo) e os pentes de memória.
 */
public enum TipoMemoria {
    DDR4("DDR4"),
    DDR5("DDR5"),
    DDR5_ECC("DDR5 ECC Registrada");

    private final String descricao;

    TipoMemoria(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
