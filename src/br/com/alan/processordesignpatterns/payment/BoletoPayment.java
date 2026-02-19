package br.com.alan.processordesignpatterns.payment;

import br.com.alan.processordesignpatterns.utils.MoneyUtils;

public class BoletoPayment implements PaymentMethod {

    @Override
    public PaymentResult pay(double amount) {
        return new PaymentResult(true,
                "Boleto gerado. Valor: " + MoneyUtils.brl(amount) + " (pagamento pendente)");
    }
}
