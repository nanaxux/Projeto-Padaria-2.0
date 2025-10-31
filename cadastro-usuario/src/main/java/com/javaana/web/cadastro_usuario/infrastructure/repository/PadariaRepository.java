package com.javaana.web.cadastro_usuario.infrastructure.repository;

import com.javaana.web.cadastro_usuario.infrastructure.entitys.Padaria;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PadariaRepository extends MongoRepository<Padaria, String> {
    // Buscar por nome (case insensitive)
    java.util.List<Padaria> findByNomeContainingIgnoreCase(String nome);

    // Buscar por categoria
    java.util.List<Padaria> findByCategoria(String categoria);
}