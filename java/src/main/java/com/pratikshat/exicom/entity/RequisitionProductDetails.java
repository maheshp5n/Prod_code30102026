package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class RequisitionProductDetails implements java.io.Serializable,OldPresist<RequisitionProductDetails>{
	
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	long id;
	
	@ManyToOne(fetch=FetchType.LAZY)
	Requisition requisition;
	
	@ManyToOne(fetch=FetchType.LAZY)
	Products products;
	
	float quantitty;
	
	

	public RequisitionProductDetails(long id) {
		this.id = id;
	}
	
	

	public RequisitionProductDetails() {
	}



	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Requisition getRequisition() {
		return requisition;
	}

	public void setRequisition(Requisition requisition) {
		this.requisition = requisition;
	}

	public Products getProducts() {
		return products;
	}

	public void setProducts(Products products) {
		this.products = products;
	}

	public float getQuantitty() {
		return quantitty;
	}

	public void setQuantitty(float quantitty) {
		this.quantitty = quantitty;
	}
	
	
	


	@jakarta.persistence.Transient transient RequisitionProductDetails old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(RequisitionProductDetails)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public RequisitionProductDetails gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
