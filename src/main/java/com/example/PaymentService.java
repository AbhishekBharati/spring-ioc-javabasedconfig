package com.example;

public class PaymentService {
    private final PaymentProcessor processor;

    // Constructor Injection :-
    public PaymentService(PaymentProcessor processor) {
        this.processor = processor;
    }

    public void makePayment(double amount){
        processor.process(amount);
    }
}
