package br.com.alan.processordesignpatterns.validation;

import br.com.alan.processordesignpatterns.domain.Order;

public class CouponValidator extends AbstractOrderValidator {

    @Override
    protected ValidationResult check(Order order) {
        String coupon = order.getCouponCode();

        if (coupon == null || coupon.isBlank()) {
            return ValidationResult.ok(); // sem cupom, segue a vida
        }

        boolean valid =
                coupon.equalsIgnoreCase("SAVE10") ||
                        coupon.equalsIgnoreCase("FRETEGRATIS");

        if (!valid) {
            return ValidationResult.fail("Cupom inválido: " + coupon);
        }

        return ValidationResult.ok();
    }
}
