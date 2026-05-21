#  Sistema de Vendas POO

A empresa fictícia **TechStore** vende produtos de informática e eletrônicos.

Atualmente os vendedores realizam os cálculos manualmente e cada forma de pagamento possui regras diferentes, causando erros frequentes no fechamento das vendas.

A direção da empresa decidiu desenvolver um sistema em **Java** utilizando conceitos de **Programação Orientada a Objetos (POO)** para organizar melhor o processo de venda.

---

# Objetivo do Projeto

Desenvolver um sistema orientado a objetos capaz de:

- cadastrar produtos;
- adicionar produtos a uma venda;
- calcular subtotal e total da compra;
- aplicar regras diferentes de pagamento;
- calcular frete utilizando interfaces;
- organizar o código utilizando boas práticas de POO.

---

# Exemplos de produtos da loja

A TechStore comercializa diversos produtos.

| Produto | Preço |
|---|---|
| Mouse Gamer | R$ 150,00 |
| Teclado Mecânico | R$ 350,00 |
| Monitor | R$ 1200,00 |

---

# Regras da Venda

Cada venda pode possuir:

- Um ou vários produtos;
- quantidade de cada produto;
- uma forma de pagamento;
- um tipo de frete.

---

# Formas de Pagamento

A TechStore trabalha com as seguintes formas de pagamento:

## PIX
- desconto de **10%** sobre o valor da compra.

## Cartão de Crédito
- permite parcelamento;
- acima de **3 parcelas**:
  - aplicar **5% de juros** sobre o valor total.

## Boleto
- taxa fixa de **R$ 2,50**.

---

# Cálculo de Frete

O cálculo do frete deverá obrigatoriamente utilizar **interfaces**, permitindo que novas formas de entrega sejam adicionadas futuramente sem alterar a estrutura principal do sistema.

---

# Interface de Frete

Criar a interface:

```java
public interface IFrete {
    double calcularFrete(double valorCompra);
}
