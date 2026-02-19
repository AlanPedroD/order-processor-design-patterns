package br.com.alan.processordesignpatterns.service;

import br.com.alan.processordesignpatterns.domain.Order;
import br.com.alan.processordesignpatterns.payment.*;
import br.com.alan.processordesignpatterns.pricing.DiscountStrategy;
import br.com.alan.processordesignpatterns.pricing.ShippingStrategy;
import br.com.alan.processordesignpatterns.validation.OrderValidator;
import br.com.alan.processordesignpatterns.validation.ValidationResult;

public class CheckoutService {

    private final OrderValidator validatorChain;
    private final ShippingStrategy shippingStrategy;
    private final DiscountStrategy discountStrategy;

    public CheckoutService(OrderValidator validatorChain,
                           ShippingStrategy shippingStrategy,
                           DiscountStrategy discountStrategy) {
        this.validatorChain = validatorChain;
        this.shippingStrategy = shippingStrategy;
        this.discountStrategy = discountStrategy;
    }

    // ✅ Novo: gera um "resumo" com todos os cálculos
    public CheckoutSummary summarize(Order order) {
        double subtotal = order.subtotal();
        double shipping = shippingStrategy.calculate(order);
        double discount = discountStrategy.calculateDiscount(order);
        double total = subtotal + shipping - discount;

        return new CheckoutSummary(subtotal, shipping, discount, total);
    }

    public PaymentResult checkout(Order order, PaymentType paymentType) {

        // 1) Validação (Chain)
        ValidationResult validation = validatorChain.validate(order);
        if (!validation.isValid()) {
            return new PaymentResult(false, "Pedido inválido: " + validation.getMessage());
        }

        // 2) Cálculos (Strategy) - usando o resumo
        CheckoutSummary summary = summarize(order);

        // 3) Pagamento (Factory)
        PaymentMethod payment = PaymentFactory.create(paymentType);
        return payment.pay(summary.getTotal());
    }
}
