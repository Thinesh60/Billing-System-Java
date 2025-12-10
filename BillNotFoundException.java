package com.wipro.bss.util;

public class BillNotFoundException extends Exception {

    @Override
    public String toString() {
        return "Bill ID does not exist.";
    }
}
