package payment;

import model.Order;
import model.PaymentReceipt;

public class PaymentContext {
    private PaymentStrategy paymentStrategy;

    public PaymentContext(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public PaymentReceipt checkout(Order order) {
        if(paymentStrategy!=null)
            return paymentStrategy.checkout(order);
        return null;
    }
}
