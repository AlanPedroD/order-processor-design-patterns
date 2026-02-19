package br.com.alan.processordesignpatterns.payment;

public interface PaymentMethod {
    PaymentResult pay(double amount);
}
