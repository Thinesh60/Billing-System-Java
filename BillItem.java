package com.wipro.bss.entity;

public class BillItem {
	private String productId;
    private int quantity;

    public BillItem(String productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    
    public String getProductId() { 
    	return productId; 
    	}
    public void setProductId(String productId) {
    	this.productId = productId; }

    public int getQuantity() { 
    	return quantity; }
    public void setQuantity(int quantity) {
    	this.quantity = quantity; }

    @Override
    public String toString() {
        return "BillItem{" +"productId='" + productId + '\'' + ", quantity=" + quantity +
'}';
    }

}
