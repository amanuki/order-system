package app.core;

public abstract class Order {
    private String orderId;
    private double basePrice;
    protected String status;

    public Order(String orderId, double basePrice) {
        this.orderId = orderId;
        this.basePrice = basePrice;
        this.status = "Pending";
    }

    public abstract double calculateTotalCost();

    public void displayOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Base Price: $" + basePrice);
        System.out.println("Status: " + status);
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice > 0) {
            this.basePrice = basePrice;
        }
    }
}
