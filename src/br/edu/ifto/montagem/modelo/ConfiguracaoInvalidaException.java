package br.edu.ifto.montagem.modelo;

/** Lançada quando o Builder recebe uma configuração incompleta ou incompatível. */
public class ConfiguracaoInvalidaException extends RuntimeException {

    public ConfiguracaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}
