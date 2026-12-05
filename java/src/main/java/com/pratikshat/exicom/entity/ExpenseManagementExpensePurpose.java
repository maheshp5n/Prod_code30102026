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
public class ExpenseManagementExpensePurpose implements java.io.Serializable,OldPresist<ExpenseManagementExpensePurpose>{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int expensePurposeId;
	String expensePurposeName;
	@ManyToOne(fetch = FetchType.LAZY)
	BusinessDomain division;
	boolean synced;
	public ExpenseManagementExpensePurpose() {
		
	}
	public ExpenseManagementExpensePurpose(int expensePurposeId) {
		this.expensePurposeId = expensePurposeId;
	}
	public int getExpensePurposeId() {
		return expensePurposeId;
	}
	public void setExpensePurposeId(int expensePurposeId) {
		this.expensePurposeId = expensePurposeId;
	}
	public String getExpensePurposeName() {
		return expensePurposeName;
	}
	public void setExpensePurposeName(String expensePurposeName) {
		this.expensePurposeName = expensePurposeName;
	}
	
	public BusinessDomain getDivision() {
		return division;
	}
	public void setDivision(BusinessDomain division) {
		this.division = division;
	}
	public boolean isSynced() {
		return synced;
	}
	public void setSynced(boolean synced) {
		this.synced = synced;
	}
	
	
	

	@jakarta.persistence.Transient transient ExpenseManagementExpensePurpose old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(ExpenseManagementExpensePurpose)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public ExpenseManagementExpensePurpose gOld() {
		return old;
	}
	public String toString() {
			return ""+expensePurposeId;
	}
}
