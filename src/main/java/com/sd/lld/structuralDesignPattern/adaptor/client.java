package com.sd.lld.structuralDesignPattern.adaptor;

public class client {
    public static void main(String[] args) {

        //without adaptor flow
        PaymentProcessor payment =  new RazorPayPayment();
        payment.pay(5000);

        //adaptor design pattern flow
        PaymentProcessor payPalPayment =  new PayPalPaymentAdaptor(new PayPalPayment());
        payPalPayment.pay(1000);
    }
}

/**Adapter Pattern = Making two incompatible interfaces work together without
 *                   modifying their existing implementations.
 *
 *                   The Adapter Design Pattern is a structural design pattern that allows objects with incompatible
 *                   interfaces to collaborate by acting as a bridge between them.
 *
 *
 *
 *
 * Key Components
 *
 * • Target: The domain-specific interface that the client code expects to interact with.(PaymentProcessor)
 * • Client: The class that interacts with objects conforming to the Target interface.
 * • Adaptee: The existing class or third-party library with a useful functionality but an incompatible interface.(PayPalPayment)
 * • Adapter: The wrapper class that implements the Target interface and holds an instance of the Adaptee, translating client requests into calls the Adaptee understands.(PayPalPaymentAdaptor)**/
