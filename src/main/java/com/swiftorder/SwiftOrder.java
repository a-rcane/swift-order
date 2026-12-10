import model.Order;
import model.OrderItem;
import model.PaymentType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

class SwiftOrder {
    public static void main(String[] args) {
        Order order = new Order(UUID.randomUUID().toString(), "abc@gmail.com");
        List<OrderItem> orderItemList = new ArrayList<>();
        for(int i=0; i<3; i++) {
            orderItemList.add(new OrderItem("Item" + i, 10+i*2d, i+1));
        }
        order.addItemList(orderItemList);
        order.checkout(PaymentType.UPI);

        System.out.println(order.toString());
    }
}
