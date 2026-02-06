package com.lpu.testt;

class UPIPayment extends Payment {

    void pay(double amount) {
        System.out.println("Payment done using UPI");
        System.out.println("Amount Paid: " + amount);
    }

}
