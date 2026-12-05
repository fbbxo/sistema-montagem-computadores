package br.edu.ifto.montagem.prototype;

/**
 * PADRÃO PROTOTYPE - interface do protótipo.
 *
 * <p>Qualquer configuração que implemente esta interface sabe criar uma
 * cópia independente de si mesma. O cliente não precisa saber como o
 * objeto foi montado (quais passos, qual fábrica) para obter outro igual.</p>
 */
public interface ConfiguracaoPrototype {

    ConfiguracaoPrototype clonar();
}
