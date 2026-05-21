package com.session07_bai5.exception;



public class HighRiskException extends RuntimeException {

    private final double amount;

    public HighRiskException(double amount) {
        super("Giao dich bi chan: So tien " + amount
                + " USD vuot nguong 10,000 USD."
                + " Yeu cau duyet thu cong.");
        this.amount = amount;
    }

    public double getAmount() { return amount; }
}