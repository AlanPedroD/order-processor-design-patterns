# Order Processor - Design Patterns (Java)

Projeto em Java puro (console) que simula um fluxo de checkout de pedidos aplicando padrões de projeto.

## ✅ Padrões aplicados

### 1) Chain of Responsibility (validações)
Pacote: `validation`

O pedido passa por uma cadeia de validações (ex.: endereço, cupom, estoque).  
A cadeia para na primeira falha e retorna o motivo.

Exemplo:
- `AddressValidator -> CouponValidator -> StockValidator`

### 2) Strategy (cálculo de frete e desconto)
Pacote: `pricing`

Regras de cálculo são trocáveis sem alterar o fluxo principal:
- Frete: `ShippingStrategy` (ex.: `FixedShipping`)
- Desconto: `DiscountStrategy` (ex.: `CouponDiscount`, `NoDiscount`)

### 3) Factory (pagamento)
Pacote: `payment`

Criação do método de pagamento centralizada em `PaymentFactory`, evitando `if/else` no código principal:
- `PIX`, `CARD`, `BOLETO`

## ▶️ Como executar
Rode a classe:
`br.com.alan.processordesignpatterns.app.Main`

## 🧪 Cenários testados
- Cupom inválido (falha na validação)
- Falta de estoque (falha na validação)
- Pagamento com cartão aprovado/recusado (regra simulada)
