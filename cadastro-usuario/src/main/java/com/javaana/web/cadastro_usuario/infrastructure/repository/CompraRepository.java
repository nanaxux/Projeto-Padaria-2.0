package com.javaana.web.cadastro_usuario.infrastructure.repository;

import com.javaana.web.cadastro_usuario.infrastructure.entitys.Compra;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompraRepository extends MongoRepository<Compra, String> {
    // Métodos customizados podem ser adicionados aqui
}