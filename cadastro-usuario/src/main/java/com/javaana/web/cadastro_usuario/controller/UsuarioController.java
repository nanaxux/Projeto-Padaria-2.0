package com.javaana.web.cadastro_usuario.controller;

import com.javaana.web.cadastro_usuario.business.UsuarioService;
import com.javaana.web.cadastro_usuario.infrastructure.entitys.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller responsável por gerenciar operações de usuários
 * Expõe endpoints REST para CRUD de usuários
 */
@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    /**
     * Cria um novo usuário no sistema
     *
     * @param usuario Dados do usuário a ser criado
     * @return ResponseEntity com status 201 (Created)
     */
    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario) {
        usuarioService.salvarUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * Busca usuário por CPF
     * O CPF pode ser enviado com ou sem máscara
     *
     * @param cpf CPF do usuário (formatado ou não)
     * @return Usuário encontrado
     */
    @GetMapping("/cpf")
    public ResponseEntity<Usuario> buscarUsuarioPorCpf(@RequestParam String cpf) {
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorCpf(cpf));
    }

    /**
     * Deleta usuário por CPF
     *
     * @param cpf CPF do usuário a ser deletado
     * @return ResponseEntity com status 200
     */
    @DeleteMapping("/cpf")
    public ResponseEntity<Void> deletarUsuarioPorCpf(@RequestParam String cpf) {
        usuarioService.deletarPorCpf(cpf);
        return ResponseEntity.ok().build();
    }

    /**
     * Atualiza usuário por CPF
     *
     * @param cpf CPF do usuário a ser atualizado
     * @param usuario Novos dados do usuário
     * @return ResponseEntity com status 200
     */
    @PutMapping("/cpf")
    public ResponseEntity<Void> atualizarUsuarioPorCpf(@RequestParam String cpf, @RequestBody Usuario usuario) {
        usuarioService.atualizarUsuarioPorCpf(cpf, usuario);
        return ResponseEntity.ok().build();
    }

    /**
     * Lista todos os usuários cadastrados
     *
     * @return Lista de todos os usuários
     */
    @GetMapping
    public ResponseEntity<List<Usuario>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    /**
     * Busca usuário por ID
     *
     * @param id ID do usuário (String no MongoDB)
     * @return Usuário encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable String id) {
        // Você precisará adicionar este método no UsuarioService
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }
}