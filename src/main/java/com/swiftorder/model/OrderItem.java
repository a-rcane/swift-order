package model;

public class OrderItem {
    private final String name;
    private final Double price;
    private Integer quantity;

    public OrderItem(String name, Double price, Integer quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return this.name;
    }

    public void updateQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getSubTotal() {
        return price*quantity;
    }

    @Override
    public String toString() {
        return "OrderItem object => {" +
                "name:'" + this.name + '\'' +
                ", price:'" + this.price + '\''+
                ", quantity:'" + this.quantity + '\''+
                '}'
                ;
    }
}
