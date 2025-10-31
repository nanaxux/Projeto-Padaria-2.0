package com.javaana.web.cadastro_usuario.business;

import com.javaana.web.cadastro_usuario.exceptions.ResourceNotFoundException;
import com.javaana.web.cadastro_usuario.infrastructure.entitys.Padaria;
import com.javaana.web.cadastro_usuario.infrastructure.repository.PadariaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Serviço responsável pela gestão de produtos da padaria
 * Realiza operações CRUD para itens da padaria
 */
@Service
@RequiredArgsConstructor
public class PadariaService {

    private final PadariaRepository repository;

    /**
     * Salva um novo item de padaria no banco de dados
     *
     * @param padaria Item da padaria a ser salvo
     * @return Item salvo com ID gerado pelo MongoDB
     */
    public Padaria salvarPadaria(Padaria padaria) {
        return repository.save(padaria);
    }

    /**
     * Busca um item de padaria pelo ID
     *
     * @param id ID do item (String no MongoDB)
     * @return Item encontrado
     * @throws ResourceNotFoundException se o item não for encontrado
     */
    public Padaria buscarPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item de padaria não encontrado com ID: " + id));
    }

    /**
     * Deleta um item de padaria pelo ID
     *
     * @param id ID do item a ser deletado (String no MongoDB)
     * @throws ResourceNotFoundException se o item não existir
     */
    public void deletarPorId(String id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Item de padaria não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }

    /**
     * Atualiza os dados de um item de padaria existente
     *
     * @param id ID do item a ser atualizado
     * @param novaPadaria Novos dados do item
     * @return Item atualizado
     * @throws ResourceNotFoundException se o item não for encontrado
     */
    public Padaria atualizarPadaria(String id, Padaria novaPadaria) {
        Padaria existente = buscarPorId(id);
        existente.setNome(novaPadaria.getNome());
        existente.setPreco(novaPadaria.getPreco());
        existente.setDescricao(novaPadaria.getDescricao()); // Adicione outros campos conforme necessário
        return repository.save(existente);
    }

    /**
     * Lista todos os itens da padaria
     *
     * @return Lista de todos os itens cadastrados
     */
    public List<Padaria> listarTodos() {
        return repository.findAll();
    }
}