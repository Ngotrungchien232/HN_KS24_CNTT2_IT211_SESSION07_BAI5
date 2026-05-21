package com.session07_bai5.model;



import java.time.LocalDateTime;

public class Transaction {

    private Long id;
    private String fromAddress;
    private String toAddress;
    private double amount;
    private String status;
    private LocalDateTime createdAt;

    public Transaction(Long id, String fromAddress,
                       String toAddress, double amount) {
        this.id = id;
        this.fromAddress = fromAddress;
        this.toAddress = toAddress;
        this.amount = amount;
        this.status = "SUCCESS";
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getFromAddress() { return fromAddress; }
    public String getToAddress() { return toAddress; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
