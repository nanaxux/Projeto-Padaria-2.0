package com.javaana.web.cadastro_usuario.infrastructure.repository;

import com.javaana.web.cadastro_usuario.infrastructure.entitys.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    // Buscar por CPF (já formatado com máscara)
    Optional<Usuario> findByCpf(String cpf);

    // Buscar por email
    Optional<Usuario> findByEmail(String email);

    // Deletar por CPF
    void deleteByCpf(String cpf);

    // Verificar existência por CPF
    boolean existsByCpf(String cpf);

    // Verificar existência por email
    boolean existsByEmail(String email);
}