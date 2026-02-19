package br.com.alan.processordesignpatterns.validation;

import br.com.alan.processordesignpatterns.domain.Address;
import br.com.alan.processordesignpatterns.domain.Order;

public class AddressValidator extends AbstractOrderValidator {

    @Override
    protected ValidationResult check(Order order) {
        Address address = order.getAddress();

        if (address == null) {
            return ValidationResult.fail("Endereço obrigatório.");
        }

        if (address.getZip() == null || address.getZip().isBlank()) {
            return ValidationResult.fail("CEP obrigatório.");
        }

        if (address.getStreet() == null || address.getStreet().isBlank()) {
            return ValidationResult.fail("Rua obrigatória.");
        }

        return ValidationResult.ok();
    }
}
