package com.javaana.web.cadastro_usuario.exceptions;

/**
 * Exceção customizada para erros de negócio específicos da aplicação
 */
public class KontaheException extends RuntimeException {

    /**
     * Construtor com mensagem de erro
     *
     * @param message Mensagem detalhada do erro
     */
    public KontaheException(String message) {
        super(message);
    }

    /**
     * Construtor com mensagem e causa
     *
     * @param message Mensagem detalhada do erro
     * @param cause Causa original da exceção
     */
    public KontaheException(String message, Throwable cause) {
        super(message, cause);
    }
}