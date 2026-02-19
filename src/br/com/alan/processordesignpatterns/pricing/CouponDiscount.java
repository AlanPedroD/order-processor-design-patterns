package br.com.alan.processordesignpatterns.pricing;

import br.com.alan.processordesignpatterns.domain.Order;

public class CouponDiscount implements DiscountStrategy {

    @Override
    public double calculateDiscount(Order order) {

        String coupon = order.getCouponCode();

        if (coupon == null) {
            return 0.0;
        }

        if (coupon.equalsIgnoreCase("SAVE10")) {
            return order.subtotal() * 0.10;
        }

        return 0.0;
    }
}
