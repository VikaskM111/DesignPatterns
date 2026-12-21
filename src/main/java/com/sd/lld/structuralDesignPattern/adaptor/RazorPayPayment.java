package com.sd.lld.structuralDesignPattern.adaptor;

public class RazorPayPayment implements PaymentProcessor{

    @Override
    public void pay(double amount) {
        System.out.println("Payment through Razorpay: " + amount);
    }
}
