package br.com.alan.processordesignpatterns.validation;

import br.com.alan.processordesignpatterns.domain.Order;

public interface OrderValidator {

    ValidationResult validate(Order order);

    OrderValidator setNext(OrderValidator next);
}
