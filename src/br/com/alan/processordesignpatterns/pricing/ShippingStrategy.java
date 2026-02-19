package br.com.alan.processordesignpatterns.pricing;

import br.com.alan.processordesignpatterns.domain.Order;

public interface ShippingStrategy {
    double calculate(Order order);
}
