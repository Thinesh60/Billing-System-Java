package com.wipro.bss.util;

public class ProductNotFoundException extends Exception {

    @Override
    public String toString() {
        return " Product ID not found in the inventory.";
    }
}
