package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public PaymentProcessor UPIProcessor() {
        return new UPIProcessor();
    }

    @Bean
    public PaymentProcessor CreditCardProcessor(){
        return new CreditCardProcessor();
    }

    @Bean
    public PaymentService paymentService(){
        return  new PaymentService(UPIProcessor());
    }
}
