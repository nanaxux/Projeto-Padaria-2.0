package com.javaana.web.cadastro_usuario.exceptions;

/**
 * Exceção lançada quando um recurso não é encontrado no banco de dados
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String id, String tipo) {
        super(tipo + " não encontrado com ID: " + id);
    }
}