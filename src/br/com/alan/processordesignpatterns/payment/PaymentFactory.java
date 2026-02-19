package br.com.alan.processordesignpatterns.payment;

public class PaymentFactory {

    public static PaymentMethod create(PaymentType type) {
        return switch (type) {
            case PIX -> new PixPayment();
            case CARD -> new CardPayment();
            case BOLETO -> new BoletoPayment();
        };
    }
}
