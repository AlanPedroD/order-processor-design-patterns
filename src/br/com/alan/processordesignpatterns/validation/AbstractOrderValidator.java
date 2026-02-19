package br.com.alan.processordesignpatterns.validation;

import br.com.alan.processordesignpatterns.domain.Order;

public abstract class AbstractOrderValidator implements OrderValidator {

    private OrderValidator next;

    @Override
    public OrderValidator setNext(OrderValidator next) {
        this.next = next;
        return next;
    }

    @Override
    public ValidationResult validate(Order order) {
        ValidationResult result = check(order);

        if (!result.isValid()) {
            return result; // para a cadeia na primeira falha
        }

        if (next == null) {
            return ValidationResult.ok(); // acabou a cadeia
        }

        return next.validate(order); // passa para o próximo
    }

    protected abstract ValidationResult check(Order order);
}
