package com.lpu.testt;

class CreditCardPayment extends Payment {

    void pay(double amount) {
        System.out.println("Payment done using Credit Card");
        System.out.println("Amount Paid: " + amount);
    }

}
