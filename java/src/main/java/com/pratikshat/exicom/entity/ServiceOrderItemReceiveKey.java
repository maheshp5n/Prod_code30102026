//package com.pratikshat.exicom.entity;
//
//import java.io.Serializable;
//
//import jakarta.persistence.Embeddable;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.OneToOne;
//
//@Embeddable
//public class ServiceOrderItemReceiveKey implements Serializable {
//    
//    @OneToOne
//    @JoinColumn(name = "item_id") // Column name for ServiceOrderItem foreign key
//    private ServiceOrderItem item;
//
//    public ServiceOrderItemReceiveKey(ServiceOrderItem serviceOrderItem) {
//		// TODO Auto-generated constructor stub
//    	
//    	this.item=serviceOrderItem;
//	}
//
//	// Getters and Setters
//    public ServiceOrderItem getItem() {
//        return item;
//    }
//
//    public void setItem(ServiceOrderItem item) {
//        this.item = item;
//    }
//
//    // Override equals and hashCode for composite key comparison
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        ServiceOrderItemReceiveKey that = (ServiceOrderItemReceiveKey) o;
//        return item.equals(that.item);
//    }
//
//    @Override
//    public int hashCode() {
//        return item.hashCode();
//    }
//
//	public Object getServiceOrder() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//}


