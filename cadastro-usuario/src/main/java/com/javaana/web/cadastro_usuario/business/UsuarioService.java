package com.javaana.web.cadastro_usuario.business;

import com.javaana.web.cadastro_usuario.exceptions.KontaheException;
import com.javaana.web.cadastro_usuario.exceptions.ResourceNotFoundException;
import com.javaana.web.cadastro_usuario.infrastructure.entitys.Usuario;
import com.javaana.web.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Serviço responsável pela gestão de usuários no sistema
 * Inclui validações e máscaras para dados sensíveis
 */
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;

    // Padrões regex para validação
    private static final Pattern CPF_PATTERN = Pattern.compile("^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private static final Pattern TELEFONE_PATTERN = Pattern.compile("^\\(\\d{2}\\)\\s\\d{4,5}-\\d{4}$");

    /**
     * Salva um novo usuário no banco de dados aplicando máscaras
     *
     * @param usuario Usuário a ser salvo
     * @throws IllegalArgumentException se dados inválidos forem fornecidos
     */
    public void salvarUsuario(Usuario usuario) {
        aplicarMascarasEValidacoes(usuario);
        repository.save(usuario);
    }

    /**
     * Busca usuário por CPF (com máscara aplicada na busca)
     *
     * @param cpf CPF do usuário (com ou sem máscara)
     * @return Usuário encontrado

     */
    public Usuario buscarUsuarioPorCpf(String cpf) {
        String cpfFormatado = aplicarMascaraCPF(removerMascaraCPF(cpf));
        return repository.findByCpf(cpfFormatado)
                .orElseThrow(() -> new KontaheException("CPF não encontrado: " + cpfFormatado));
    }

    /**
     * Deleta usuário por CPF
     *
     * @param cpf CPF do usuário a ser deletado
     */
    public void deletarPorCpf(String cpf) {
        String cpfFormatado = aplicarMascaraCPF(removerMascaraCPF(cpf));
        repository.deleteByCpf(cpfFormatado);
    }

    /**
     * Atualiza usuário por CPF aplicando máscaras nos novos dados
     *
     * @param cpf CPF do usuário a ser atualizado
     * @param usuario Novos dados do usuário

     */
    public void atualizarUsuarioPorCpf(String cpf, Usuario usuario) {
        String cpfFormatado = aplicarMascaraCPF(removerMascaraCPF(cpf));

        Usuario usuarioEntity = repository.findByCpf(cpfFormatado)
                .orElseThrow(() -> new KontaheException("Usuário não encontrado com CPF: " + cpfFormatado));

        // Aplica máscaras nos novos dados antes de atualizar
        if (usuario.getNome() != null) {
            usuarioEntity.setNome(usuario.getNome().trim());
        }
        if (usuario.getEmail() != null) {
            usuarioEntity.setEmail(validarEFormatarEmail(usuario.getEmail()));
        }
        if (usuario.getTelefone() != null) {
            usuarioEntity.setTelefone(aplicarMascaraTelefone(usuario.getTelefone()));
        }
        if (usuario.getDataNascimento() != null) {
            usuarioEntity.setDataNascimento(usuario.getDataNascimento());
        }

        repository.save(usuarioEntity);
    }

    /**
     * Lista todos os usuários cadastrados
     *
     * @return Lista de todos os usuários
     */
    public List<Usuario> listarTodos() {
        return repository.findAll();
    }

    // ========== MÉTODOS PRIVADOS PARA MÁSCARAS E VALIDAÇÕES ==========

    /**
     * Aplica máscaras e validações em um usuário
     */
    private void aplicarMascarasEValidacoes(Usuario usuario) {
        if (usuario.getCpf() != null) {
            usuario.setCpf(aplicarMascaraCPF(removerMascaraCPF(usuario.getCpf())));
        }
        if (usuario.getTelefone() != null) {
            usuario.setTelefone(aplicarMascaraTelefone(usuario.getTelefone()));
        }
        if (usuario.getEmail() != null) {
            usuario.setEmail(validarEFormatarEmail(usuario.getEmail()));
        }
        validarUsuario(usuario);
    }

    /**
     * Aplica máscara no CPF: 000.000.000-00
     */
    private String aplicarMascaraCPF(String cpf) {
        String cpfLimpo = removerMascaraCPF(cpf);
        if (cpfLimpo.length() != 11) {
            throw new IllegalArgumentException("CPF deve conter 11 dígitos");
        }
        return cpfLimpo.replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
    }

    /**
     * Remove máscara do CPF
     */
    private String removerMascaraCPF(String cpf) {
        return cpf.replaceAll("[^\\d]", "");
    }

    /**
     * Aplica máscara no telefone: (00) 00000-0000
     */
    private String aplicarMascaraTelefone(String telefone) {
        String telefoneLimpo = telefone.replaceAll("[^\\d]", "");
        if (telefoneLimpo.length() == 11) {
            return telefoneLimpo.replaceAll("(\\d{2})(\\d{5})(\\d{4})", "($1) $2-$3");
        } else if (telefoneLimpo.length() == 10) {
            return telefoneLimpo.replaceAll("(\\d{2})(\\d{4})(\\d{4})", "($1) $2-$3");
        } else {
            throw new IllegalArgumentException("Telefone deve conter 10 ou 11 dígitos");
        }
    }

    /**
     * Valida e formata email
     */
    private String validarEFormatarEmail(String email) {
        String emailFormatado = email.toLowerCase().trim();
        if (!EMAIL_PATTERN.matcher(emailFormatado).matches()) {
            throw new IllegalArgumentException("Email inválido: " + email);
        }
        return emailFormatado;
    }

    /**
     * Valida dados do usuário
     */
    private void validarUsuario(Usuario usuario) {
        if (usuario.getCpf() != null && !CPF_PATTERN.matcher(usuario.getCpf()).matches()) {
            throw new IllegalArgumentException("CPF deve estar no formato: 000.000.000-00");
        }
        if (usuario.getTelefone() != null && !TELEFONE_PATTERN.matcher(usuario.getTelefone()).matches()) {
            throw new IllegalArgumentException("Telefone deve estar no formato: (00) 00000-0000");
        }
    }
    /**
     * Busca usuário por ID
     *
     * @param id ID do usuário
     * @return Usuário encontrado
     * @throws ResourceNotFoundException se usuário não for encontrado
     */
    public Usuario buscarPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com ID: " + id));
    }
}