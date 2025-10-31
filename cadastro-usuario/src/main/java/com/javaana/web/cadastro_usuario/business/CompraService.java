package com.javaana.web.cadastro_usuario.business;

import com.javaana.web.cadastro_usuario.dto.CompraRequestDTO;
import com.javaana.web.cadastro_usuario.infrastructure.entitys.Compra;
import com.javaana.web.cadastro_usuario.infrastructure.entitys.Padaria;
import com.javaana.web.cadastro_usuario.infrastructure.entitys.Usuario;
import com.javaana.web.cadastro_usuario.infrastructure.repository.CompraRepository;
import com.javaana.web.cadastro_usuario.infrastructure.repository.PadariaRepository;
import com.javaana.web.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Serviço responsável pela gestão de compras no sistema
 * Gerencia operações de criação e processamento de compras
 */
@Service
@RequiredArgsConstructor
public class CompraService {

    private final CompraRepository compraRepository;
    private final UsuarioRepository usuarioRepository;
    private final PadariaRepository padariaRepository;

    /**
     * Cria uma nova compra com base nos dados fornecidos no DTO
     *
     * @param dto DTO contendo dados da compra (usuário e produtos)
     * @return Compra salva no banco de dados
     * @throws RuntimeException se usuário não for encontrado
     */
    public Compra criarCompraComDTO(CompraRequestDTO dto) {
        // Busca usuário - MongoDB usa String como ID
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + dto.getUsuarioId()));

        // Busca produtos - MongoDB usa String como ID
        List<Padaria> produtos = padariaRepository.findAllById(dto.getProdutosIds());

        Compra compra = Compra.builder()
                .usuario(usuario)
                .produtos(produtos)
                .dataCompra(LocalDateTime.now())
                .valorTotal(calcularValorTotal(produtos))
                .build();

        return compraRepository.save(compra);
    }

    /**
     * Calcula o valor total de uma lista de produtos
     *
     * @param produtos Lista de produtos da padaria
     * @return Valor total somado dos produtos
     */
    private Double calcularValorTotal(List<Padaria> produtos) {
        return produtos.stream()
                .mapToDouble(p -> p.getPreco() != null ? p.getPreco() : 0.0)
                .sum();
    }
}