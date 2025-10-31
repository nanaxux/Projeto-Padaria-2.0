package com.javaana.web.cadastro_usuario.dto;

import lombok.Data;
import java.util.List;

/**
 * DTO para receber dados de criação de compra
 * Contém IDs do usuário e produtos
 */
@Data
public class CompraRequestDTO {
    private String usuarioId; // MongoDB usa String como ID
    private List<String> produtosIds; // MongoDB usa String como ID
}