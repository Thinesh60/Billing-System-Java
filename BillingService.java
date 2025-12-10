package com.wipro.bss.service;

import com.wipro.bss.entity.*;
import com.wipro.bss.util.*;
import java.util.ArrayList;

public class BillingService {

    private ArrayList<User> users;
    private ArrayList<Product> products;
    private ArrayList<Bill> bills;

    public BillingService(ArrayList<User> users, ArrayList<Product> products, ArrayList<Bill> bills) {
        this.users = users;
        this.products = products;
        this.bills = bills;
    }
    public boolean validateUser(String userId) throws InvalidUserException {
        for (User u : users) {
            if (u.getUserId().equals(userId))
                return true;
        }
        throw new InvalidUserException();  
    }
    public Product findProduct(String productId) throws ProductNotFoundException {
        for (Product p : products) {
            if (p.getProductId().equals(productId))
                return p;
        }
        throw new ProductNotFoundException();   
    }

   
    public void checkStock(String productId, int quantity)
            throws OutOfStockException, ProductNotFoundException {

        Product p = findProduct(productId);

        if (quantity <= 0) {
            throw new OutOfStockException();
        }

        if (p.getStock() < quantity) {
            throw new OutOfStockException();
        }
    }
    private double calculateTotal(ArrayList<BillItem> items) throws ProductNotFoundException {
        double total = 0.0;

        for (BillItem item : items) {
            Product p = findProduct(item.getProductId());
            total += p.getPrice() * item.getQuantity();
        }

        return total;
    }
    public Bill generateBill(String userId, ArrayList<BillItem> items)
            throws InvalidUserException, ProductNotFoundException,
            OutOfStockException, BillingOperationException {

        validateUser(userId);

        if (items == null || items.isEmpty()) {
            throw new BillingOperationException();
        }

        for (BillItem item : items) {
            if (item.getQuantity() <= 0) {
                throw new BillingOperationException();
            }
            checkStock(item.getProductId(), item.getQuantity());
        }

        double total = calculateTotal(items);

        for (BillItem item : items) {
            Product p = findProduct(item.getProductId());
            p.setStock(p.getStock() - item.getQuantity());
        }

        String billId = "B" + System.currentTimeMillis();

        Bill newBill = new Bill(billId, userId, new ArrayList<>(items), total);
        bills.add(newBill);

        return newBill;
    }
    public void cancelBill(String billId)
            throws BillNotFoundException, ProductNotFoundException {

        Bill bill = null;

        for (Bill b : bills) {
            if (b.getBillId().equals(billId)) {
                bill = b;
                break;
            }
        }

        if (bill == null) {
            throw new BillNotFoundException();
        }

        for (BillItem item : bill.getItems()) {
            Product p = findProduct(item.getProductId());
            p.setStock(p.getStock() + item.getQuantity());
        }

        bills.remove(bill);
    }

    public void printUserBills(String userId) throws ProductNotFoundException {

        System.out.println("Bills for user: " + userId);

        boolean found = false;

        for (Bill b : bills) {
            if (b.getUserId().equals(userId)) {

                found = true;

                System.out.println("Bill ID: " + b.getBillId());
                System.out.println("Total: " + b.getTotalAmount());
                System.out.println("Items:");

                for (BillItem item : b.getItems()) {
                    Product p = findProduct(item.getProductId());
                    System.out.println(" - " + p.getProductName() +
                            " (id:" + p.getProductId() + ") x " +
                            item.getQuantity() +
                            " @ " + p.getPrice());
                }

                System.out.println("--");
            }
        }

        if (!found) {
            System.out.println("No bills found for user " + userId);
        }
    }

    
    public ArrayList<Product> getProducts() {
        return products;
    }
}
