package com.lpu.testt;

public class Main {
    public static void main(String[] args){
        Payment p1 = new CreditCardPayment();
        Payment p2 = new UPIPayment();

        p1.pay(1500.0);
        p2.pay(500.0);

    }
}
