package com.example;

public class CreditCardProcessor implements PaymentProcessor{
    @Override
    public void process(double amount){
        System.out.println("Processing the payment via CreditCard..." + amount);
    }
}
