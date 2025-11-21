package com.springtut.Tutorial;

import org.springframework.stereotype.Component;

@Component
public class RazorpayPaymentService {

    public String pay(){
        String payment = "Razorpay Payment";
        System.out.println("Payment From: "+payment);
        return payment;
    }
}
