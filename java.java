// =========================================================
// RELATÓRIO DE AUDITORIA DE BIG DATA (Paradigma Funcional)
// Auditores: [Seu Nome] e [Nome do Colega]
// 
// 1. Defina com suas palavras a diferença entre '.filter()' e '.map()'. O que o Array de saída tem de diferente do Array de entrada em cada caso?
// R: O '.filter()' filtra os elementos, retornando um novo array que possui MENOS ou a mesma quantidade de itens, mas mantendo a estrutura original deles. O '.map()' transforma os dados, retornando um novo array com EXATAMENTE o mesmo tamanho do original, porém modificando o formato de cada item (ex: transformando um objeto em uma string).
// 
// 2. O que o método '.reduce()' faz? Por que ele precisa de um parâmetro extra (o "acumulador") que o map e filter não precisam?
// R: O '.reduce()' reduz um array inteiro a um único valor final (uma soma, uma string, etc). Ele precisa do "acumulador" porque funciona como uma memória viva que vai somando/guardando o resultado de cada iteração à medida que percorre a lista.
// 
// 3. Por que o código usando "filter/map/reduce" (Declarativo) é considerado melhor no mercado de trabalho do que um monte de laços "for" (Imperativo)?
// R: O código declarativo foca no "O QUE" deve ser feito e não no "COMO" gerenciar contadores (i++). Isso elimina variáveis soltas no escopo global, evita bugs de indexação e torna o código infinitamente mais legível, limpo e fácil de testar em sistemas de Big Data.
// =========================================================

class Voo {
    constructor(codigo, companhia, status, passageiros) {
        this.codigo = codigo;
        this.companhia = companhia;
        this.status = status;
        this.passageiros = passageiros;
    }
}

// Simulando nosso Array de Objetos já "Hidratados" (Instâncias reais)
const frotaAtiva = [
    new Voo("G3-111", "Gol", "Confirmado", 150),
    new Voo("LA-222", "Latam", "Atrasado", 200),
    new Voo("AD-333", "Azul", "Atrasado", 120),
    new Voo("AF-444", "AirFrance", "No Solo", 300)
];

console.log("=== RELATÓRIO DO DEV JÚNIOR ===");

// 1. O JÚNIOR QUERIA APENAS OS CÓDIGOS DOS VOOS ATRASADOS
let codigosAtrasados = [];
for (let i = 0; i < frotaAtiva.length; i++) {
    if (frotaAtiva[i].status === "Atrasado") {
        codigosAtrasados.push(frotaAtiva[i].codigo);
    }
}
console.log("Voos Atrasados:", codigosAtrasados);

// 2. O JÚNIOR QUERIA A SOMA DE TODOS OS PASSAGEIROS
let totalPassageiros = 0;
for (let i = 0; i < frotaAtiva.length; i++) {
    totalPassageiros += frotaAtiva[i].passageiros;
}
console.log("Total de Passageiros voando:", totalPassageiros);


// =========================================================
// === SOLUÇÃO REFATORADA (ENGENHARIA DE DADOS - SÊNIOR) ===
// =========================================================
console.log("\n=== RELATÓRIO DO DEV SÊNIOR ===");

// 1. Filtra os voos atrasados e mapeia apenas os seus códigos (20 linhas virando 1 linha)
const codigosAtrasadosSenior = frotaAtiva.filter(voo => voo.status === "Atrasado").map(voo => voo.codigo);
console.log("Voos Atrasados (Sênior):", codigosAtrasadosSenior);

// 2. Soma todos os passageiros usando reduce (1 linha)
const totalPassageirosSenior = frotaAtiva.reduce((acumulador, voo) => acumulador + voo.passageiros, 0);
console.log("Total de Passageiros voando (Sênior):", totalPassageirosSenior);


// Vincular os dados ao HTML do painel do aeroporto (Interface Visual)
document.addEventListener("DOMContentLoaded", () => {
    document.getElementById("atrasados").innerText = codigosAtrasadosSenior.join(", ");
    document.getElementById("passageiros").innerText = totalPassageirosSenior + " passageiros";
});