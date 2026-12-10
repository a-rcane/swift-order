package payment.paymentStrategyImpl;

import model.*;
import payment.PaymentStrategy;

public class CardPayment implements PaymentStrategy {

    @Override
    public PaymentReceipt checkout(Order order) {
        PaymentReceipt paymentReceipt = new PaymentReceipt();
        paymentReceipt.setPaymentType(PaymentType.UPI);
        double cardProcessingFeePercentage = 0.02;
        return getPaymentReceipt(order, paymentReceipt, cardProcessingFeePercentage);
    }

    static PaymentReceipt getPaymentReceipt(Order order, PaymentReceipt paymentReceipt, double cardProcessingFeePercentage) {
        double total = order.calculateTotal();
        double cardProcessingFee = cardProcessingFeePercentage*total;
        paymentReceipt.setTxnAmount(total + cardProcessingFee);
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

