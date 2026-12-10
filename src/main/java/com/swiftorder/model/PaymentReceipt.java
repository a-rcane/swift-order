package model;

import java.util.Date;
import java.util.UUID;

public class PaymentReceipt {
    private final String txnId;
    private double txnAmount;
    private PaymentType paymentType;
    private Date createdAt;
    private PaymentState paymentState;

    public PaymentReceipt() {
        this.txnId = UUID.randomUUID().toString();
        this.createdAt = new Date();
    }

    public PaymentReceipt(double txnAmount, PaymentType paymentType) {
        this.txnId = UUID.randomUUID().toString();
        this.txnAmount = txnAmount;
        this.paymentType = paymentType;
        this.createdAt = new Date();
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public void setPaymentState(PaymentState paymentState) {
        this.paymentState = paymentState;
    }

    public void setCreatedAt() {
        this.createdAt = new Date();
    }

    public void setTxnAmount(double txnAmount) {
        this.txnAmount = txnAmount;
    }

    public String getTxnId() {
        return txnId;
    }

    public double getTxnAmount() {
        return txnAmount;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public PaymentState getPaymentState() {
        return paymentState;
    }

    @Override
    public String toString() {
        return "PaymentReceipt{" +
                "txnId='" + txnId + '\'' +
                ", txnAmount=" + txnAmount +
                ", paymentType=" + paymentType +
                ", createdAt=" + createdAt +
                ", paymentState=" + paymentState +
                '}';
    }
}
