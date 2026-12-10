import model.Order;
import model.OrderItem;
import payment.PaymentStrategy;
import payment.paymentStrategyImpl.GiftCardPayment;
import payment.paymentStrategyImpl.UpiPayment;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

class SwiftOrder {
    public static void main(String[] args) {
        Order order1 = new Order(UUID.randomUUID().toString(), "abc@gmail.com");
        List<OrderItem> orderItemList1 = new ArrayList<>();
        for(int i=0; i<3; i++) {
            orderItemList1.add(new OrderItem("Item" + i, 10+i*2d, i+1));
        }
        order1.addItemList(orderItemList1);

        PaymentStrategy upiPaymentStrategy = new UpiPayment();
        order1.setUpiId("987643210@abcc");
        order1.checkout(upiPaymentStrategy);

        System.out.println(order1.toString());


        Order order2 = new Order(UUID.randomUUID().toString(), "def@gmail.com");
        List<OrderItem> orderItemList2 = new ArrayList<>();
        for(int i=0; i<2; i++) {
            orderItemList2.add(new OrderItem("Item" + i, 11+i*2d, i+2));
        }
        order2.addItemList(orderItemList2);

        PaymentStrategy giftCardPaymentStrategy = new GiftCardPayment();
        order2.setGiftCardNumber("ABAB1212");
        order2.setGiftCardBalance(10.0);
        order2.checkout(giftCardPaymentStrategy);

        System.out.println(order2.toString());
    }
}
