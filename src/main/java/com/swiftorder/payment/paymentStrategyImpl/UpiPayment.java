package payment.paymentStrategyImpl;

import model.*;
import payment.PaymentStrategy;

public class UpiPayment implements PaymentStrategy {

    @Override
    public PaymentReceipt checkout(Order order) {
        PaymentReceipt paymentReceipt = new PaymentReceipt();
        paymentReceipt.setPaymentType(PaymentType.UPI);
        double upiProcessingFee = 10d;
        return getPaymentReceipt(order, paymentReceipt, upiProcessingFee);
    }

    static PaymentReceipt getPaymentReceipt(Order order, PaymentReceipt paymentReceipt, double upiProcessingFee) {
        paymentReceipt.setTxnAmount(order.calculateTotal() + upiProcessingFee);
        if (order.getUpiId() != null && !order.getUpiId().isEmpty()) {
            order.updateState(Status.PAID);
            paymentReceipt.setPaymentState(PaymentState.COMPLETED);
            return paymentReceipt;
        }

        order.updateState(Status.FAILED);
        paymentReceipt.setPaymentState(PaymentState.FAILED);
        return paymentReceipt;
    }
}
