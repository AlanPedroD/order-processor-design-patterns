package br.com.alan.processordesignpatterns.payment;

import br.com.alan.processordesignpatterns.utils.MoneyUtils;

public class PixPayment implements PaymentMethod {

    @Override
    public PaymentResult pay(double amount) {
        return new PaymentResult(true, "PIX aprovado. Valor: " + MoneyUtils.brl(amount));
    }
}
