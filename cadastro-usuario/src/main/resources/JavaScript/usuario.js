/**
 * Script de gerenciamento de usuários para Padaria Doce Sabor
 * Responsável por:
 * - Aplicar máscaras em campos de formulário
 * - Validar dados antes do envio
 * - Integrar com API REST do backend
 * - Gerenciar redirecionamento
 *
 * @author Padaria Doce Sabor
 * @version 1.0
 * @since 2025
 */

// Configurações da API
const API_CONFIG = {
    BASE_URL: 'http://localhost:8080',
    ENDPOINTS: {
        USUARIOS: '/usuarios',
        BUSCAR_POR_CPF: '/usuarios/cpf'
    },
    HEADERS: {
        'Content-Type': 'application/json'
    }
};

/**
 * Aplica máscara de CPF no formato: 000.000.000-00
 * @param {string} cpf - CPF sem máscara
 * @returns {string} CPF formatado
 */
function aplicarMascaraCPF(cpf) {
    // Remove qualquer caractere não numérico
    cpf = cpf.replace(/\D/g, '');

    // Aplica a máscara
    cpf = cpf.replace(/(\d{3})(\d)/, '$1.$2');
    cpf = cpf.replace(/(\d{3})(\d)/, '$1.$2');
    cpf = cpf.replace(/(\d{3})(\d{1,2})$/, '$1-$2');

    return cpf;
}

/**
 * Aplica máscara de telefone no formato: (00) 00000-0000
 * @param {string} telefone - Telefone sem máscara
 * @returns {string} Telefone formatado
 */
function aplicarMascaraTelefone(telefone) {
    // Remove qualquer caractere não numérico
    telefone = telefone.replace(/\D/g, '');

    // Aplica máscara baseada no tamanho
    if (telefone.length === 11) {
        telefone = telefone.replace(/(\d{2})(\d{5})(\d{4})/, '($1) $2-$3');
    } else if (telefone.length === 10) {
        telefone = telefone.replace(/(\d{2})(\d{4})(\d{4})/, '($1) $2-$3');
    }

    return telefone;
}

/**
 * Remove máscara do CPF (deixa apenas números)
 * @param {string} cpf - CPF com máscara
 * @returns {string} CPF sem máscara
 */
function removerMascaraCPF(cpf) {
    return cpf.replace(/\D/g, '');
}

/**
 * Valida se o CPF é válido (formato e dígitos verificadores)
 * @param {string} cpf - CPF a ser validado
 * @returns {boolean} True se CPF é válido
 */
function validarCPF(cpf) {
    cpf = removerMascaraCPF(cpf);

    // Verifica se tem 11 dígitos e não é uma sequência repetida
    if (cpf.length !== 11 || /^(\d)\1+$/.test(cpf)) {
        return false;
    }

    // Cálculo dos dígitos verificadores
    let soma = 0;
    let resto;

    for (let i = 1; i <= 9; i++) {
        soma += parseInt(cpf.substring(i-1, i)) * (11 - i);
    }

    resto = (soma * 10) % 11;
    if ((resto === 10) || (resto === 11)) resto = 0;
    if (resto !== parseInt(cpf.substring(9, 10))) return false;

    soma = 0;
    for (let i = 1; i <= 10; i++) {
        soma += parseInt(cpf.substring(i-1, i)) * (12 - i);
    }

    resto = (soma * 10) % 11;
    if ((resto === 10) || (resto === 11)) resto = 0;
    if (resto !== parseInt(cpf.substring(10, 11))) return false;

    return true;
}

/**
 * Valida se o email tem formato válido
 * @param {string} email - Email a ser validado
 * @returns {boolean} True se email é válido
 */
function validarEmail(email) {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
}

/**
 * Valida se a data de nascimento é válida (usuário deve ter pelo menos 12 anos)
 * @param {string} dataNascimento - Data no formato YYYY-MM-DD
 * @returns {boolean} True se data é válida
 */
function validarDataNascimento(dataNascimento) {
    const dataNasc = new Date(dataNascimento);
    const hoje = new Date();
    const idadeMinima = new Date(hoje.getFullYear() - 12, hoje.getMonth(), hoje.getDate());

    return dataNasc <= idadeMinima && dataNasc > new Date('1900-01-01');
}

/**
 * Exibe mensagem para o usuário
 * @param {string} mensagem - Texto da mensagem
 * @param {string} tipo - Tipo: 'sucesso', 'erro', 'aviso'
 */
function exibirMensagem(mensagem, tipo = 'sucesso') {
    const divMensagem = document.getElementById('mensagem');
    divMensagem.innerHTML = mensagem;
    divMensagem.className = `mensagem ${tipo}`;

    // Remove a mensagem após 5 segundos (exceto para sucesso que redireciona)
    if (tipo !== 'sucesso') {
        setTimeout(() => {
            divMensagem.innerHTML = '';
            divMensagem.className = '';
        }, 5000);
    }
}

/**
 * Verifica se usuário já existe pelo CPF
 * @param {string} cpf - CPF a ser verificado
 * @returns {Promise<boolean>} True se usuário existe
 */
async function verificarUsuarioExistente(cpf) {
    try {
        const cpfSemMascara = removerMascaraCPF(cpf);
        const response = await fetch(`${API_CONFIG.BASE_URL}${API_CONFIG.ENDPOINTS.BUSCAR_POR_CPF}?cpf=${cpfSemMascara}`);
        return response.ok;
    } catch (error) {
        console.error('Erro ao verificar usuário:', error);
        return false;
    }
}

/**
 * Envia dados do usuário para a API
 * @param {Object} usuarioData - Dados do usuário
 * @returns {Promise<Object>} Resposta da API
 */
async function cadastrarUsuario(usuarioData) {
    try {
        const response = await fetch(`${API_CONFIG.BASE_URL}${API_CONFIG.ENDPOINTS.USUARIOS}`, {
            method: 'POST',
            headers: API_CONFIG.HEADERS,
            body: JSON.stringify(usuarioData)
        });

        if (!response.ok) {
            throw new Error(`Erro HTTP: ${response.status}`);
        }

        return await response.json();
    } catch (error) {
        console.error('Erro ao cadastrar usuário:', error);
        throw error;
    }
}

/**
 * Valida todos os campos do formulário
 * @param {Object} formData - Dados do formulário
 * @returns {Object} Resultado da validação {valido: boolean, erros: string[]}
 */
function validarFormulario(formData) {
    const erros = [];

    // Valida nome
    if (!formData.nome || formData.nome.trim().length < 2) {
        erros.push('Nome deve ter pelo menos 2 caracteres');
    }

    // Valida CPF
    if (!validarCPF(formData.cpf)) {
        erros.push('CPF inválido');
    }

    // Valida data de nascimento
    if (!validarDataNascimento(formData.dataNascimento)) {
        erros.push('Você deve ter pelo menos 12 anos para se cadastrar');
    }

    // Valida email
    if (!validarEmail(formData.email)) {
        erros.push('Email inválido');
    }

    // Valida telefone
    const telefoneSemMascara = formData.telefone.replace(/\D/g, '');
    if (telefoneSemMascara.length < 10 || telefoneSemMascara.length > 11) {
        erros.push('Telefone inválido');
    }

    return {
        valido: erros.length === 0,
        erros: erros
    };
}

/**
 * Processa o envio do formulário de cadastro
 * @param {Event} event - Evento de submit
 */
async function handleFormSubmit(event) {
    event.preventDefault();

    // Coleta dados do formulário
    const formData = {
        nome: document.getElementById('nome').value.trim(),
        cpf: document.getElementById('cpf').value,
        dataNascimento: document.getElementById('dataNascimento').value,
        email: document.getElementById('email').value.trim(),
        telefone: document.getElementById('telefone').value
    };

    // Valida dados
    const validacao = validarFormulario(formData);
    if (!validacao.valido) {
        exibirMensagem(validacao.erros.join('<br>'), 'erro');
        return;
    }

    // Verifica se usuário já existe
    try {
        const usuarioExiste = await verificarUsuarioExistente(formData.cpf);
        if (usuarioExiste) {
            exibirMensagem('CPF já cadastrado no sistema', 'erro');
            return;
        }
    } catch (error) {
        exibirMensagem('Erro ao verificar cadastro. Tente novamente.', 'erro');
        return;
    }

    // Prepara dados para envio (aplica máscaras finais)
    const usuarioParaEnvio = {
        nome: formData.nome,
        cpf: aplicarMascaraCPF(formData.cpf),
        dataNascimento: formData.dataNascimento,
        email: formData.email.toLowerCase(),
        telefone: aplicarMascaraTelefone(formData.telefone),
        dataCadastro: new Date().toISOString().split('T')[0],
        ativo: true
    };

    // Envia para API
    try {
        exibirMensagem('Cadastrando usuário...', 'aviso');

        await cadastrarUsuario(usuarioParaEnvio);

        exibirMensagem('Cadastro realizado com sucesso! Redirecionando...', 'sucesso');

        // Redireciona após 2 segundos
        setTimeout(() => {
            window.location.href = 'home.html';
        }, 2000);

    } catch (error) {
        exibirMensagem('Erro ao cadastrar usuário. Tente novamente.', 'erro');
    }
}

/**
 * Configura máscaras nos campos de entrada
 */
function configurarMascaras() {
    // Máscara para CPF
    const cpfInput = document.getElementById('cpf');
    cpfInput.addEventListener('input', function(e) {
        let value = e.target.value.replace(/\D/g, '');
        value = value.substring(0, 11);
        e.target.value = aplicarMascaraCPF(value);
    });

    // Máscara para telefone
    const telefoneInput = document.getElementById('telefone');
    telefoneInput.addEventListener('input', function(e) {
        let value = e.target.value.replace(/\D/g, '');
        value = value.substring(0, 11);
        e.target.value = aplicarMascaraTelefone(value);
    });

    // Limita data máxima (12 anos atrás)
    const dataInput = document.getElementById('dataNascimento');
    const hoje = new Date();
    const dataMaxima = new Date(hoje.getFullYear() - 12, hoje.getMonth(), hoje.getDate());
    dataInput.max = dataMaxima.toISOString().split('T')[0];
}

/**
 * Inicializa a aplicação quando o DOM estiver carregado
 */
function inicializarAplicacao() {
    console.log('🚀 Inicializando Padaria Doce Sabor...');

    // Configura máscaras
    configurarMascaras();

    // Configura evento de submit
    const form = document.getElementById('cadastroForm');
    if (form) {
        form.addEventListener('submit', handleFormSubmit);
        console.log('✅ Formulário de cadastro inicializado');
    } else {
        console.error('❌ Formulário não encontrado');
    }

    console.log('✅ Aplicação inicializada com sucesso');
}

// Inicializa quando o DOM estiver pronto
document.addEventListener('DOMContentLoaded', inicializarAplicacao);

// Exporta funções para testes (se necessário)
if (typeof module !== 'undefined' && module.exports) {
    module.exports = {
        aplicarMascaraCPF,
        aplicarMascaraTelefone,
        validarCPF,
        validarEmail,
        validarDataNascimento
    };
}