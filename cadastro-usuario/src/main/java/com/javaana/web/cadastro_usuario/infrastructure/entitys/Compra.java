package com.javaana.web.cadastro_usuario.infrastructure.entitys;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Entidade que representa uma compra no sistema
 * Mapeada para a coleção "compras" no MongoDB
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "compras") // MongoDB collection
public class Compra {

    @Id
    private String id; // MongoDB usa String como ID

    @DBRef // Referência a outra coleção
    private Usuario usuario;

    @DBRef // Referência a uma lista de produtos
    private List<Padaria> produtos;

    private LocalDateTime dataCompra;

    private Double valorTotal;
}