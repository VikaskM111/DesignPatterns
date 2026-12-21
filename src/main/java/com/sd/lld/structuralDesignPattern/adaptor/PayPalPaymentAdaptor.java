package com.sd.lld.structuralDesignPattern.adaptor;

public class PayPalPaymentAdaptor implements PaymentProcessor{

    private PayPalPayment payPalPayment;

    public PayPalPaymentAdaptor(PayPalPayment payPalPayment) {
        this.payPalPayment = payPalPayment;
    }

    @Override
    public void pay(double amount) {
        payPalPayment.makePayment(amount);
    }
}
