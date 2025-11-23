package com.springtut.Tutorial;

import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "payment.provider", havingValue = "razorpay")
public class RazorpayPaymentService implements PaymentService {

    public String pay(){
        String payment = "Razorpay Payment";
        System.out.println("Payment From: "+payment);
        return payment;
    }
}
