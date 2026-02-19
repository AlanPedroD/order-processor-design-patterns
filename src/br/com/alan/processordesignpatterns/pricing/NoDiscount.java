package br.com.alan.processordesignpatterns.pricing;

import br.com.alan.processordesignpatterns.domain.Order;

public class NoDiscount implements DiscountStrategy {

    @Override
    public double calculateDiscount(Order order) {
        return 0.0;
    }
}
