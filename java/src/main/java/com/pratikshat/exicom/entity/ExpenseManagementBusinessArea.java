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
public class ExpenseManagementBusinessArea implements java.io.Serializable,OldPresist<ExpenseManagementBusinessArea>{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int BusinessAreaId;
	String BusinessAreaName;
	@ManyToOne(fetch = FetchType.LAZY)
	BusinessDomain division;
	boolean synced;
	public ExpenseManagementBusinessArea() {
		
	}
	public ExpenseManagementBusinessArea(int businessAreaId) {
		this.BusinessAreaId = businessAreaId;
	}
	public int getBusinessAreaId() {
		return BusinessAreaId;
	}
	public void setBusinessAreaId(int businessAreaId) {
		this.BusinessAreaId = businessAreaId;
	}
	public String getBusinessAreaName() {
		return BusinessAreaName;
	}
	public void setBusinessAreaName(String businessAreaName) {
		this.BusinessAreaName = businessAreaName;
	}
	
	public boolean isSynced() {
		return synced;
	}
	public void setSynced(boolean synced) {
		this.synced = synced;
	}
	public BusinessDomain getDivision() {
		return division;
	}
	public void setDivision(BusinessDomain division) {
		this.division = division;
	}
	
	

	@jakarta.persistence.Transient transient ExpenseManagementBusinessArea old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(ExpenseManagementBusinessArea)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public ExpenseManagementBusinessArea gOld() {
		return old;
	}
	public String toString() {
			return ""+BusinessAreaId;
	}
}
