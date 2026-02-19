package br.com.alan.processordesignpatterns.service;

public class CheckoutSummary {
    private final double subtotal;
    private final double shipping;
    private final double discount;
    private final double total;

    public CheckoutSummary(double subtotal, double shipping, double discount, double total) {
        this.subtotal = subtotal;
        this.shipping = shipping;
        this.discount = discount;
        this.total = total;
    }

    public double getSubtotal() { return subtotal; }
    public double getShipping() { return shipping; }
    public double getDiscount() { return discount; }
    public double getTotal() { return total; }
}
