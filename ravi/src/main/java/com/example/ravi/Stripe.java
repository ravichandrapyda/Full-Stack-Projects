package com.example.ravi;


import org.springframework.stereotype.Component;

@Component
public class Stripe {

    public String Pay(){

        String payment = "Stripe Payment ";
        System.out.println("Payment received from:"+payment);
        return  payment;
    }
}
