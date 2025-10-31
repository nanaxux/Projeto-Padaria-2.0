package com.javaana.web.cadastro_usuario.infrastructure.entitys;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDate;

/**
 * Entidade que representa um usuário no sistema
 * Mapeada para a coleção "usuarios" no MongoDB
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "usuarios") // MongoDB collection
public class Usuario {

    @Id
    private String id; // MongoDB usa String como ID

    private String nome;

    @Indexed(unique = true) // Índice único para CPF
    private String cpf;

    private LocalDate dataNascimento;

    @Indexed(unique = true) // Índice único para email
    private String email;

    private String telefone;

    // Campos adicionais para melhor controle
    private LocalDate dataCadastro;
    private Boolean ativo;
}