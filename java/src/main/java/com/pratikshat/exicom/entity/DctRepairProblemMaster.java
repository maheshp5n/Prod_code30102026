package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class DctRepairProblemMaster implements java.io.Serializable,OldPresist<DctRepairProblemMaster>{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	@ManyToOne(fetch=FetchType.LAZY)
	Products product;
	
	String faultName;
	@ManyToOne(fetch = FetchType.LAZY)
	DctRepairProblemMaster parentFault;
	String resolution;
	
	public DctRepairProblemMaster() {}
	
	public DctRepairProblemMaster(Long id) {
		this.id=id;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Products getProduct() {
		return product;
	}
	public void setProduct(Products product) {
		this.product = product;
	}
	public String getFaultName() {
		return faultName;
	}
	public void setFaultName(String faultName) {
		this.faultName = faultName;
	}
	public DctRepairProblemMaster getParentFault() {
		return parentFault;
	}
	public void setParentFault(DctRepairProblemMaster parentFault) {
		this.parentFault = parentFault;
	}
	public String getResolution() {
		return resolution;
	}
	public void setResolution(String resolution) {
		this.resolution = resolution;
	}
	
	
	

	@jakarta.persistence.Transient transient DctRepairProblemMaster old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(DctRepairProblemMaster)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public DctRepairProblemMaster gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
