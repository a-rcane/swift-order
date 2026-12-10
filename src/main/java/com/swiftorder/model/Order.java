package model;

import java.util.ArrayList;
import java.util.List;


public class Order {
    private final String orderId;
    private String customerEmail;
    private final List<OrderItem> orderItemList = new ArrayList<>();
    private Status status;

    public Order(String orderId, String customerEmail) {
        this.orderId = orderId;
        this.customerEmail = customerEmail;
        this.status = Status.CREATED;
    }

    public void updateEmail(String email) {
        this.customerEmail = email;
    }

    public void updateState(Status status) {
        this.status = status;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void addItemToOrder(OrderItem orderItem) {
        this.orderItemList.add(orderItem);
    }

    public void addItemList(List<OrderItem> orderItemList) {
        this.orderItemList.addAll(orderItemList);
    }

    public Double calculateTotal() {
        final Double[] total = {0d};
        this.orderItemList.forEach(orderItem -> {
            total[0] +=orderItem.getSubTotal();
        });

        return total[0];
    }

    public void checkout(PaymentType paymentType) {
        Double orderTotal = calculateTotal();
        Double paymentCharges;
        try {
            paymentCharges = fetchPaymentCharges(paymentType);
        } catch (Exception e) {
            System.out.println("Invalid payment, order failed");
            this.status = Status.FAILED;
            return;
        }
        Double txnAmount = orderTotal + paymentCharges;
        this.status = Status.PAID;
        try {
            sendNotification(NotificationType.EMAIL);
        } catch (Exception e) {
            System.out.println("Unsupported notification");
        }
    }

    private Double fetchPaymentCharges(PaymentType paymentType) throws RuntimeException{
        switch (paymentType) {
            case UPI -> {
                return 10d;
            }
            case CARD -> {
                return 12d;
            }
            case GIFT_CARD -> {
                return 2d;
            }
            default -> {
                throw new RuntimeException("unsupported payment");
            }
        }
    }

    private void sendNotification(NotificationType notificationType) throws RuntimeException{
        switch (notificationType) {
            case EMAIL -> {
                System.out.println("Confirmation sent to " + this.customerEmail);
            }
            case SMS -> {
                System.out.println("Confirmation sms mock");
            }
            case WHATSAPP -> {
                System.out.println("Confirmation whatsapp mock");
            }
            default -> {
                throw new RuntimeException("unsupported notification");
            }
        }
    }

    @Override
    public String toString() {
        return "Order object => {" +
                "orderId:'" + this.orderId + '\'' +
                ", customerEmail:'" + this.customerEmail + '\''+
                ", state:'" + this.status + '\''+
                ", orderItemList:'" + this.orderItemList + '\''+
                '}'
                ;
    }
}
