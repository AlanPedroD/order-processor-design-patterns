package br.com.alan.processordesignpatterns.pricing;

import br.com.alan.processordesignpatterns.domain.Order;

public class FixedShipping implements ShippingStrategy {

    private double fee;

    public FixedShipping(double fee) {
        this.fee = fee;
    }

    @Override
    public double calculate(Order order) {
        return fee;
    }
}
