package com.sd.lld.structuralDesignPattern.adaptor;

public class PayPalPayment {

    public void makePayment(double amount){
        System.out.println("Payment through PayPal: " + amount);
    }
}
