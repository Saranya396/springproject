package com.order;

import java.util.List;

public class Order {

    private String orderId;
    private String customerName;
    private double discountRate;
    private List<OrderItem> items;

    public Order() {
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Order: ").append(orderId)
          .append(" | Customer: ").append(customerName).append("\n");

        double total = 0;
        for (OrderItem it : items) {
            double line = it.lineTotal();
            total += line;
            sb.append(it.getProduct())
              .append(" x").append(it.getQty())
              .append(" @").append(it.getPrice())
              .append(" = ").append(line)
              .append("\n");
        }

        double discount = total * (discountRate / 100.0);

        sb.append("Total: ").append(total).append("\n");
        sb.append("Discount(").append(discountRate).append("%): ")
          .append(discount).append("\n");
        sb.append("Payable: ").append(total - discount);

        return sb.toString();
    }
}
