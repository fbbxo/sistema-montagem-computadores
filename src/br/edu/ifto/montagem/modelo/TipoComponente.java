package br.edu.ifto.montagem.modelo;

/**
 * Tipos de componente que um computador pode ter.
 * A ordem das constantes define a ordem em que os componentes são exibidos.
 */
public enum TipoComponente {
    PROCESSADOR("Processador"),
    MEMORIA("Memória"),
    ARMAZENAMENTO("Armazenamento"),
    PLACA_DE_VIDEO("Placa de vídeo"),
    SISTEMA_OPERACIONAL("Sistema operacional");

    private final String rotulo;

    TipoComponente(String rotulo) {
        this.rotulo = rotulo;
    }

    public String getRotulo() {
        return rotulo;
    }
}
