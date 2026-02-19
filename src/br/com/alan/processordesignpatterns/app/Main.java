package br.com.alan.processordesignpatterns.app;

import br.com.alan.processordesignpatterns.domain.*;
import br.com.alan.processordesignpatterns.payment.*;
import br.com.alan.processordesignpatterns.pricing.*;
import br.com.alan.processordesignpatterns.service.CheckoutService;
import br.com.alan.processordesignpatterns.validation.*;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // 1) Dados do pedido
        Customer customer = new Customer("Alan", "alan@email.com");

        Address address = new Address(
                "Rua A",
                "123",
                "Centro",
                "Maceió",
                "57000-000"
        );

        OrderItem item1 = new OrderItem("SKU1", "Mouse", 2, 100.00);
        OrderItem item2 = new OrderItem("SKU2", "Teclado", 1, 300.00);

        // Troque cupom para "INVALIDO" pra ver falha na validação
        Order order = new Order(customer, address, List.of(item1, item2), "SAVE10");

        // 2) Chain of Responsibility (validação)
        OrderValidator chain = new AddressValidator();
        chain.setNext(new CouponValidator())
                .setNext(new StockValidator());

        // 3) Strategy (frete/desconto)
        ShippingStrategy shipping = new FixedShipping(20.0);

        DiscountStrategy discount =
                (order.getCouponCode() != null && !order.getCouponCode().isBlank())
                        ? new CouponDiscount()
                        : new NoDiscount();

        // 4) Serviço que amarra tudo
        CheckoutService checkoutService = new CheckoutService(chain, shipping, discount);

        // 5) Factory (pagamento)
        PaymentResult result = checkoutService.checkout(order, PaymentType.CARD);

        // 6) Saída final
        System.out.println("===== CHECKOUT =====");
        System.out.println("Subtotal: " + MoneyFormatter.brl(order.subtotal()));
        System.out.println("Frete: " + MoneyFormatter.brl(shipping.calculate(order)));
        System.out.println("Desconto: " + MoneyFormatter.brl(discount.calculateDiscount(order)));

        System.out.println("Sucesso: " + result.isSuccess());
        System.out.println("Mensagem: " + result.getMessage());
    }
}
