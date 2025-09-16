package com.example;

public class UPIProcessor implements PaymentProcessor {
    @Override
    public void process(double amount){
        System.out.println("Processing the payement via upi..." + amount);
    }
}
