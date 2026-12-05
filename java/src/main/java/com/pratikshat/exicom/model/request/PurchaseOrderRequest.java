package com.pratikshat.exicom.model.request;

import java.util.Date;

public class PurchaseOrderRequest {
	String poNumber;
	String circle;
	String customerName;
	Date poDate;
	String activity;
	String itemDescription;
	int quantity;
	float ratePerUnit;
	long total;
	
	public String getPoNumber() {
		return poNumber;
	}
	
	public String getCircle() {
		return circle;
	}
	
	public String getCustomerName() {
		return customerName;
	}
	
	public Date getPoDate() {
		return poDate;
	}
	
	public String getActivity() {
		return activity;
	}
	
	public String getItemDescription() {
		return itemDescription;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public float getRatePerUnit() {
		return ratePerUnit;
	}
	
	public long getTotal() {
		return total;
	}
	
	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}
	
	public void setCircle(String circle) {
		this.circle = circle;
	}
	
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	public void setPoDate(Date poDate) {
		this.poDate = poDate;
	}
	
	public void setActivity(String activity) {
		this.activity = activity;
	}
	
	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}
	
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public void setRatePerUnit(float ratePerUnit) {
		this.ratePerUnit = ratePerUnit;
	}
	
	public void setTotal(long total) {
		this.total = total;
	}
}
