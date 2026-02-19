package br.com.alan.processordesignpatterns.pricing;

import br.com.alan.processordesignpatterns.domain.Order;

public interface DiscountStrategy {
    double calculateDiscount(Order order);
}
