package com.javaana.web.cadastro_usuario.controller;

import com.javaana.web.cadastro_usuario.business.PadariaService;
import com.javaana.web.cadastro_usuario.infrastructure.entitys.Padaria;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller responsável por gerenciar operações de produtos da padaria
 * Expõe endpoints REST para CRUD de itens da padaria
 */
@RestController
@RequestMapping("/padaria")
@RequiredArgsConstructor
public class PadariaController {

    private final PadariaService padariaService;

    /**
     * Endpoint para salvar um novo item de padaria
     * Retorna HTTP 201 (Created) ao salvar com sucesso
     *
     * @param padaria Item da padaria a ser salvo
     * @return ResponseEntity com status 201
     */
    @PostMapping
    public ResponseEntity<Void> salvarPadaria(@RequestBody Padaria padaria) {
        padariaService.salvarPadaria(padaria);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * Endpoint para buscar um item de padaria pelo ID
     * Exemplo de chamada: GET /padaria/{id}
     *
     * @param id ID do item (String no MongoDB)
     * @return Item da padaria encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<Padaria> buscarPorId(@PathVariable String id) {
        return ResponseEntity.ok(padariaService.buscarPorId(id));
    }

    /**
     * Endpoint para listar todos os itens da padaria
     *
     * @return Lista de todos os itens cadastrados
     */
    @GetMapping
    public ResponseEntity<List<Padaria>> listarTodos() {
        return ResponseEntity.ok(padariaService.listarTodos());
    }

    /**
     * Endpoint para deletar um item de padaria pelo ID
     * Exemplo de chamada: DELETE /padaria/{id}
     *
     * @param id ID do item a ser deletado
     * @return ResponseEntity com status 200
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPorId(@PathVariable String id) {
        padariaService.deletarPorId(id);
        return ResponseEntity.ok().build();
    }

    /**
     * Endpoint para atualizar um item de padaria pelo ID
     * Exemplo de chamada: PUT /padaria/{id}
     *
     * @param id ID do item a ser atualizado
     * @param padaria Novos dados do item
     * @return ResponseEntity com status 200
     */
    @PutMapping("/{id}")
    public ResponseEntity<Padaria> atualizarPadaria(@PathVariable String id, @RequestBody Padaria padaria) {
        Padaria atualizada = padariaService.atualizarPadaria(id, padaria);
        return ResponseEntity.ok(atualizada);
    }
}