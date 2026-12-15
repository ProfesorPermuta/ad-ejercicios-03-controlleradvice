package com.repaso.controlleradvice;

public class OutOfStockException extends RuntimeException {
    public OutOfStockException(String product, int available) {
        super("Stock insuficiente para '" + product + "': quedan " + available);
    }
}
