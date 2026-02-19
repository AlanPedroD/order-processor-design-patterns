package br.com.alan.processordesignpatterns.payment;

import br.com.alan.processordesignpatterns.utils.MoneyUtils;

public class CardPayment implements PaymentMethod {

    @Override
    public PaymentResult pay(double amount) {
        if (amount > 1000) {
            return new PaymentResult(false,
                    "Cartão recusado (limite insuficiente). Valor: " + MoneyUtils.brl(amount));
        }
        return new PaymentResult(true, "Cartão aprovado. Valor: " + MoneyUtils.brl(amount));
    }
}
