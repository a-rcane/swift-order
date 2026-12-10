package model;

import payment.PaymentStrategy;

import java.util.ArrayList;
import java.util.List;


public class Order {
    private final String orderId;
    private String customerEmail;
    private final List<OrderItem> orderItemList = new ArrayList<>();
    private Status status;
    private String upiId;
    private String cardNumber;
    private String giftCardNumber;
    private double giftCardBalance;

    public Order(String orderId, String customerEmail) {
        this.orderId = orderId;
        this.customerEmail = customerEmail;
        this.status = Status.CREATED;
    }

    public String getCustomerEmail() { return customerEmail; }

    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public List<OrderItem> getOrderItemList() { return orderItemList; }

    public Status getStatus() { return status; }

    public void setStatus(Status status) { this.status = status; }

    public String getUpiId() { return upiId; }

    public void setUpiId(String upiId) { this.upiId = upiId; }

    public String getCardNumber() { return cardNumber; }

    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }

    public String getGiftCardNumber() { return giftCardNumber; }

    public void setGiftCardNumber(String giftCardNumber) { this.giftCardNumber = giftCardNumber; }

    public double getGiftCardBalance() { return giftCardBalance; }

    public void setGiftCardBalance(double giftCardBalance) { this.giftCardBalance = giftCardBalance; }

    public void updateEmail(String email) {
        this.customerEmail = email;
    }

    public void updateState(Status status) {
        this.status = status;
    }

    public String getOrderId() { return this.orderId; }

    public void addItemToOrder(OrderItem orderItem) {
        this.orderItemList.add(orderItem);
    }

    public void addItemList(List<OrderItem> orderItemList) {
        this.orderItemList.addAll(orderItemList);
    }

    public Double calculateTotal() {
        return this.orderItemList.stream().mapToDouble(OrderItem::getSubTotal).sum();
    }

    public void checkout(PaymentStrategy paymentStrategy) {
        PaymentReceipt paymentReceipt = paymentStrategy.checkout(this);
        System.out.println(paymentReceipt.toString());
        if(paymentReceipt.getPaymentState().equals(PaymentState.COMPLETED))
            sendNotification(NotificationType.EMAIL);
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
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", customerEmail='" + customerEmail + '\'' +
                ", orderItemList=" + orderItemList +
                ", status=" + status +
                ", upiId='" + upiId + '\'' +
                ", cardNumber='" + cardNumber + '\'' +
                ", giftCardNumber='" + giftCardNumber + '\'' +
                ", giftCardBalance=" + giftCardBalance +
                ", totalAmount=" + calculateTotal() +
                '}';
    }
}
