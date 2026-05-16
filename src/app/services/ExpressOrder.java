package app.services;

import app.core.Order;

public class ExpressOrder extends Order {
    private double expressFee;

    public ExpressOrder(String orderId, double basePrice, double expressFee) {
        super(orderId, basePrice);
        this.expressFee = expressFee;
    }

    @Override
    public double calculateTotalCost() {
        return getBasePrice() + expressFee;
    }

    @Override
    public void displayOrderDetails() {
        super.displayOrderDetails();
        System.out.println("Delivery Type: Express");
        System.out.println("Total Cost: $" + calculateTotalCost());
    }
}
