package com.javaana.web.cadastro_usuario.infrastructure.entitys;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Entidade que representa um produto da padaria
 * Mapeada para a coleção "padaria" no MongoDB
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "padaria") // MongoDB collection
public class Padaria {

    @Id
    private String id; // MongoDB usa String como ID

    private String nome;

    private Double preco;

    // Campos adicionais que podem ser úteis
    private String descricao;
    private String categoria;
    private Boolean disponivel;
}