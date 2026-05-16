package app.services;

import app.core.Order;

public class StandardOrder extends Order {
    private double shippingFee;

    public StandardOrder(String orderId, double basePrice, double shippingFee) {
        super(orderId, basePrice);
        this.shippingFee = shippingFee;
    }

    @Override
    public double calculateTotalCost() {
        return getBasePrice() + shippingFee;
    }

    @Override
    public void displayOrderDetails() {
        super.displayOrderDetails();
        System.out.println("Delivery Type: Standard");
        System.out.println("Total Cost: $" + calculateTotalCost());
    }
}
