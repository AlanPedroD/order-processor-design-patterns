package br.com.alan.processordesignpatterns.validation;

import br.com.alan.processordesignpatterns.domain.Order;
import br.com.alan.processordesignpatterns.domain.OrderItem;

public class StockValidator extends AbstractOrderValidator {

    @Override
    protected ValidationResult check(Order order) {

        // Simulação simples: se pedir mais de 5 unidades de qualquer item, falha
        for (OrderItem item : order.getItems()) {
            if (item.getQuantity() > 5) {
                return ValidationResult.fail("Sem estoque para o SKU: " + item.getSku());
            }
        }

        return ValidationResult.ok();
    }
}
