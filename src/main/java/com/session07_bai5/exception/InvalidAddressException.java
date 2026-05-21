package com.session07_bai5.exception;


public class InvalidAddressException extends RuntimeException {

    private final String address;

    public InvalidAddressException(String address) {
        super("Dia chi vi khong hop le: '"
                + address + "'. Yeu cau toi thieu 5 ky tu.");
        this.address = address;
    }

    public String getAddress() { return address; }
}