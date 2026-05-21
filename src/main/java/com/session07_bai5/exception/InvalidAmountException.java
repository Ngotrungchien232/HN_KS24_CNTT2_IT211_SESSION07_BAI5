package com.session07_bai5.exception;



public class InvalidAmountException extends RuntimeException {

    private final double amount;

    public InvalidAmountException(double amount) {
        super("So tien giao dich khong hop le: "
                + amount + ". So tien phai lon hon 0.");
        this.amount = amount;
    }

    public double getAmount() { return amount; }
}
