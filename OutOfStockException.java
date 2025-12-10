package com.wipro.bss.util;

public class OutOfStockException extends Exception {

    @Override
    public String toString() {
        return " Requested quantity outofstock.";
    }
}
