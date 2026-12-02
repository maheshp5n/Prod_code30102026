package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class ProductLineItemProductState implements java.io.Serializable,OldPresist<ProductLineItemProductState>{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long productStateId;
	String productStateName;
	boolean synced;
	public ProductLineItemProductState() {
		
	}
	public ProductLineItemProductState(long productStateId) {
		this.productStateId = productStateId;
	}
	public long getProductStateId() {
		return productStateId;
	}
	public void setProductStateId(long productStateId) {
		this.productStateId = productStateId;
	}
	public String getProductStateName() {
		return productStateName;
	}
	public void setProductStateName(String productStateName) {
		this.productStateName = productStateName;
	}
	public boolean isSynced() {
		return synced;
	}
	public void setSynced(boolean synced) {
		this.synced = synced;
	}
	
	

	@jakarta.persistence.Transient transient ProductLineItemProductState old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(ProductLineItemProductState)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public ProductLineItemProductState gOld() {
		return old;
	}
	public String toString() {
			return ""+productStateId;
	}
}
