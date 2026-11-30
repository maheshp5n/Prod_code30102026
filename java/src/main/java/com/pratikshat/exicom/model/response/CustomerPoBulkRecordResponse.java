package com.pratikshat.exicom.model.response;

import java.time.LocalDate;
import java.util.Date;

public class CustomerPoBulkRecordResponse {

	
	String poNumber;
	
	String poDate;
	
	String poValidityDate;
	
    String account;
	
	String circle;
	
	String activity;
	
	String itemDescription;
	
	String ratePerUnit;
	
	String totalQuantity;
	
	String totalAmount;
	
	String siteId;
	
	String remark;
	
	String status;
	
	String reason;

	
	public String getPoNumber() {
		return poNumber;
	}


	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}


	public String getPoDate() {
		return poDate;
	}


	public void setPoDate(String poDate) {
		this.poDate = poDate;
	}


	public String getPoValidityDate() {
		return poValidityDate;
	}


	public void setPoValidityDate(String poValidityDate) {
		this.poValidityDate = poValidityDate;
	}


	public String getAccount() {
		return account;
	}


	public void setAccount(String account) {
		this.account = account;
	}


	public String getCircle() {
		return circle;
	}


	public void setCircle(String circle) {
		this.circle = circle;
	}


	public String getActivity() {
		return activity;
	}


	public void setActivity(String activity) {
		this.activity = activity;
	}


	public String getItemDescription() {
		return itemDescription;
	}


	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}


	public String getRatePerUnit() {
		return ratePerUnit;
	}


	public void setRatePerUnit(String ratePerUnit) {
		this.ratePerUnit = ratePerUnit;
	}


	public String getTotalQuantity() {
		return totalQuantity;
	}


	public void setTotalQuantity(String totalQuantity) {
		this.totalQuantity = totalQuantity;
	}


	public String getTotalAmount() {
		return totalAmount;
	}


	public void setTotalAmount(String totalAmount) {
		this.totalAmount = totalAmount;
	}


	public String getSiteId() {
		return siteId;
	}


	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}


	public String getRemark() {
		return remark;
	}


	public void setRemark(String remark) {
		this.remark = remark;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public String getReason() {
		return reason;
	}


	public void setReason(String reason) {
		this.reason = reason;
	}


	@Override
	public String toString() {
		return "CustomerPoBulkRecordResponse [poNumber=" + poNumber + ", poDate=" + poDate + ", poValidityDate="
				+ poValidityDate + ", account=" + account + ", circle=" + circle + ", activity=" + activity
				+ ", itemDescription=" + itemDescription + ", ratePerUnit=" + ratePerUnit + ", totalQuantity="
				+ totalQuantity + ", totalAmount=" + totalAmount + ", siteId=" + siteId + ", remark=" + remark
				+ ", status=" + status + ", reason=" + reason + "]";
	}
}
