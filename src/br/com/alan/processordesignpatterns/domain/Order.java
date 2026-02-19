package br.com.alan.processordesignpatterns.domain;

import java.util.List;

public class Order {

    private Customer customer;
    private Address address;
    private List<OrderItem> items;
    private String couponCode;

    public Order(Customer customer, Address address, List<OrderItem> items, String couponCode) {
        this.customer = customer;
        this.address = address;
        this.items = items;
        this.couponCode = couponCode;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Address getAddress() {
        return address;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public double subtotal() {
        return items.stream()
                .mapToDouble(OrderItem::total)
                .sum();
    }
}
