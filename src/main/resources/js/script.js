 // Cole este conteúdo dentro do seu script.js (ou use como arquivo separado).
// Duas funções: fechar o menu do celular ao clicar em um link e
// marcar em verde o link da seção que está na tela.

const menuToggle = document.getElementById('menu-toggle');
const linksMenu = document.querySelectorAll('.container-pages a');

// 1) fecha o menu do celular depois de clicar em um link
linksMenu.forEach(function (link) {
    link.addEventListener('click', function () {
        menuToggle.checked = false;
    });
});

// 2) marca o link da seção visível (classe .ativo)
const secoes = Array.from(linksMenu)
    .map(function (link) { return document.querySelector(link.getAttribute('href')); })
    .filter(Boolean);

const observador = new IntersectionObserver(function (entradas) {
    entradas.forEach(function (entrada) {
        if (entrada.isIntersecting) {
            linksMenu.forEach(function (link) {
                link.classList.toggle('ativo', link.getAttribute('href') === '#' + entrada.target.id);
            });
        }
    });
}, { rootMargin: '-45% 0px -50% 0px' });

secoes.forEach(function (secao) { observador.observe(secao); });