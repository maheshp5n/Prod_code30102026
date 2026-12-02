package com.pratikshat.exicom.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class OtherChargesExpense implements java.io.Serializable,OldPresist<OtherChargesExpense>{

	@Id
	@GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	long id;
	
	String manualId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	ExpenseManagement expenseManagement;
	
	@ManyToOne(fetch = FetchType.LAZY)
	OtherChargesTypes otherChargesType;
	
	Date date;
	String billNo;
	double amount;
	@Column(length=1000)
	String remark;
	
	@ManyToOne(fetch = FetchType.LAZY)
	EmployeeDetails createdBy;
	Date createDate;
	
	@ManyToOne(fetch=FetchType.LAZY)
	EmployeeDetails modifiedBy;
	Date modifiedDate;
	
	@ManyToOne(fetch=FetchType.LAZY)
	EmployeeDetails ownerDetails;

	boolean isDeleted;
	
	double amountToDisbursed;
	
	public OtherChargesExpense() {
		
	}

	public OtherChargesExpense(long id) {
		this.id = id;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getManualId() {
		return manualId;
	}

	public void setManualId(String manualId) {
		this.manualId = manualId;
	}

	public ExpenseManagement getExpenseManagement() {
		return expenseManagement;
	}

	public void setExpenseManagement(ExpenseManagement expenseManagement) {
		this.expenseManagement = expenseManagement;
	}

	public OtherChargesTypes getOtherChargesType() {
		return otherChargesType;
	}

	public void setOtherChargesType(OtherChargesTypes otherChargesType) {
		this.otherChargesType = otherChargesType;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public EmployeeDetails getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(EmployeeDetails createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public EmployeeDetails getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(EmployeeDetails modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public Date getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public EmployeeDetails getOwnerDetails() {
		return ownerDetails;
	}

	public void setOwnerDetails(EmployeeDetails ownerDetails) {
		this.ownerDetails = ownerDetails;
	}

	public boolean isDeleted() {
		return isDeleted;
	}

	public void setDeleted(boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public double getAmountToDisbursed() {
		return amountToDisbursed;
	}

	public void setAmountToDisbursed(double amountToDisbursed) {
		this.amountToDisbursed = amountToDisbursed;
	}
	
	
	

	@jakarta.persistence.Transient transient OtherChargesExpense old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(OtherChargesExpense)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public OtherChargesExpense gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
