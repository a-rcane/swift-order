package payment;

import model.Order;
import model.PaymentReceipt;

public interface PaymentStrategy {
    PaymentReceipt checkout(Order order);
}
