package com.javaana.web.cadastro_usuario.controller;

import com.javaana.web.cadastro_usuario.dto.CompraRequestDTO;
import com.javaana.web.cadastro_usuario.business.CompraService;
import com.javaana.web.cadastro_usuario.infrastructure.entitys.Compra;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller responsável por gerenciar operações de compras
 * Expõe endpoints REST para criação de compras
 */
@RestController
@RequestMapping("/compras")
@RequiredArgsConstructor
public class CompraController {

    private final CompraService compraService;

    /**
     * Cria uma nova compra com base nos dados fornecidos
     *
     * @param dto DTO contendo dados da compra (usuário e produtos)
     * @return Compra criada com status 201 (Created)
     */
    @PostMapping
    public ResponseEntity<Compra> criarCompra(@RequestBody CompraRequestDTO dto) {
        Compra novaCompra = compraService.criarCompraComDTO(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaCompra);
    }
}