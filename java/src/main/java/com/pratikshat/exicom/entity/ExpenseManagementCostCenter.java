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
public class ExpenseManagementCostCenter implements java.io.Serializable,OldPresist<ExpenseManagementCostCenter>{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int costCenterId;
	String costCenterName;
	@ManyToOne(fetch = FetchType.LAZY)
	BusinessDomain division;
	boolean synced;
	public ExpenseManagementCostCenter() {
	
	}
	public ExpenseManagementCostCenter(int costCenterId) {
		this.costCenterId = costCenterId;
	}
	public int getCostCenterId() {
		return costCenterId;
	}
	public void setCostCenterId(int costCenterId) {
		this.costCenterId = costCenterId;
	}
	public String getCostCenterName() {
		return costCenterName;
	}
	public void setCostCenterName(String costCenterName) {
		this.costCenterName = costCenterName;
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
	
	
	

	@jakarta.persistence.Transient transient ExpenseManagementCostCenter old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(ExpenseManagementCostCenter)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public ExpenseManagementCostCenter gOld() {
		return old;
	}
	public String toString() {
			return ""+costCenterId;
	}
}
