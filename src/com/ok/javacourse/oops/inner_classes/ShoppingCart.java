package com.ok.javacourse.oops.inner_classes;

public class ShoppingCart {
    private double totalAmount;

    public ShoppingCart(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void doPayment(Payment payment){
        payment.pay(totalAmount);
    }
}