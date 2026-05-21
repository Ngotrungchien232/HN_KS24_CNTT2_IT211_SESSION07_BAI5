package com.session07_bai5.dto;



public class TransactionRequest {

    private String fromAddress;
    private String toAddress;
    private double amount;

    public TransactionRequest() {}

    public TransactionRequest(String fromAddress,
                              String toAddress,
                              double amount) {
        this.fromAddress = fromAddress;
        this.toAddress = toAddress;
        this.amount = amount;
    }

    public String getFromAddress() { return fromAddress; }
    public String getToAddress() { return toAddress; }
    public double getAmount() { return amount; }
    public void setFromAddress(String fromAddress) {
        this.fromAddress = fromAddress;
    }
    public void setToAddress(String toAddress) {
        this.toAddress = toAddress;
    }
    public void setAmount(double amount) { this.amount = amount; }
}
