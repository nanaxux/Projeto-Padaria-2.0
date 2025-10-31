document.getElementById("cadastroForm").addEventListener("submit", function(e) {
    e.preventDefault();

    const nome = document.getElementById("nome").value;
    const cpf = document.getElementById("cpf").value;
    const dataNascimento = document.getElementById("dataNascimento").value;
    const email = document.getElementById("email").value;
    const telefone = document.getElementById("telefone").value;

    const mensagemDiv = document.getElementById("mensagem");

    if (nome && cpf && dataNascimento && email && telefone) {
        mensagemDiv.textContent = `🍪 Usuário ${nome} cadastrado com sucesso!`;
        mensagemDiv.style.color = "green";
        document.getElementById("cadastroForm").reset();
    } else {
        mensagemDiv.textContent = "⚠️ Preencha todos os campos corretamente.";
        mensagemDiv.style.color = "red";
    }
});
// script.js - usa event delegation e aguarda DOM
document.addEventListener('DOMContentLoaded', () => {
    const productsGrid = document.querySelector('.products');
    const cartList = document.getElementById('cart-list');
    const cartTotal = document.getElementById('cart-total');
    const checkoutBtn = document.getElementById('checkout');

    let cart = [];

    function formatBRL(value){
        return value.toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' });
    }

    // delegação: captura cliques nos botões "Adicionar"
    productsGrid.addEventListener('click', (event) => {
        const btn = event.target.closest('.add-btn');
        if (!btn) return;
        const card = btn.closest('.card');
        const name = card.dataset.name || 'Produto';
        const price = parseFloat(card.dataset.price) || 0;
        addToCart({ name, price });
    });

    // delegação para remover no próprio UL do carrinho
    cartList.addEventListener('click', (event) => {
        const rem = event.target.closest('.remove-btn');
        if (!rem) return;
        const idx = Number(rem.dataset.index);
        if (!Number.isNaN(idx)) {
            cart.splice(idx, 1);
            renderCart();
        }
    });

    checkoutBtn.addEventListener('click', () => {
        if (cart.length === 0) {
            alert('Seu carrinho está vazio!');
            return;
        }
        const total = cart.reduce((s, i) => s + i.price, 0);
        alert(`Pedido finalizado! Total: ${formatBRL(total)}`);
        cart = [];
        renderCart();
    });

    function addToCart(item){
        cart.push(item);
        renderCart();
    }

    function renderCart(){
        cartList.innerHTML = '';
        cart.forEach((it, idx) => {
            const li = document.createElement('li');
            li.innerHTML = `
        <span>${it.name} — ${formatBRL(it.price)}</span>
        <button class="remove-btn" data-index="${idx}" aria-label="Remover ${it.name}">Remover</button>
      `;
            cartList.appendChild(li);
        });
        const total = cart.reduce((s, i) => s + i.price, 0);
        cartTotal.textContent = `Total: ${formatBRL(total)}`;
    }

    // inicializa (caso queira pré-carregar algo)
    renderCart();
});

