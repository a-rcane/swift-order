package model;

public class OrderItem {
    private final String name;
    private final double price;
    private int quantity;

    public OrderItem(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return this.name;
    }

    public void updateQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubTotal() {
        return price*quantity;
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }
}
