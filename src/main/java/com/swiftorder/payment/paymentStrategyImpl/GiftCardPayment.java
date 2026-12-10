package payment.paymentStrategyImpl;

import model.*;
import payment.PaymentStrategy;

public class GiftCardPayment implements PaymentStrategy {

    @Override
    public PaymentReceipt checkout(Order order) {
        PaymentReceipt paymentReceipt = new PaymentReceipt();
        paymentReceipt.setPaymentType(PaymentType.GIFT_CARD);
        double availableBalance = order.getGiftCardBalance();
        return getPaymentReceipt(order, paymentReceipt, availableBalance);
    }

    static PaymentReceipt getPaymentReceipt(Order order, PaymentReceipt paymentReceipt, double availableBalance) {
        double total = order.calculateTotal();
        paymentReceipt.setTxnAmount(total);
        if(availableBalance < total || order.getGiftCardNumber() == null || order.getGiftCardNumber().isEmpty()) {
            order.updateState(Status.FAILED);
            paymentReceipt.setPaymentState(PaymentState.FAILED);
            return paymentReceipt;
        }

        order.updateState(Status.PAID);
        paymentReceipt.setPaymentState(PaymentState.COMPLETED);
        return paymentReceipt;
    }
}

