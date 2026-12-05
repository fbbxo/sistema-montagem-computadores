package br.edu.ifto.montagem.modelo;

/**
 * Regras de compatibilidade entre peças, usadas pelo Builder (na montagem)
 * e pelo Computador (quando um clone tem uma peça substituída).
 */
public final class RegrasDeCompatibilidade {

    private RegrasDeCompatibilidade() {
    }

    public static void verificarMemoria(Processador processador, Memoria pente) {
        if (pente.getTipoMemoria() != processador.getMemoriaSuportada()) {
            throw new ConfiguracaoInvalidaException(String.format(
                    "Incompatível: o processador %s suporta %s, mas o pente %s é %s",
                    processador.getModelo(), processador.getMemoriaSuportada().getDescricao(),
                    pente.getModelo(), pente.getTipoMemoria().getDescricao()));
        }
    }
}
