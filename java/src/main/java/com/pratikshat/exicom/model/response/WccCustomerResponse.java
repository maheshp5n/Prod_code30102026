package com.pratikshat.exicom.model.response;

import java.util.List;

public class WccCustomerResponse {
	
	String manualId;
	Integer totalQuantity;
	Integer usedQuantity;
	Double usedAmount;
    Double remainingAmount;
	List<ServiceAppointmentRes> serviceAppointment;
	
	
	public String getManualId() {
		return manualId;
	}

	public void setManualId(String manualId) {
		this.manualId = manualId;
	}

	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	public Integer getUsedQuantity() {
		return usedQuantity;
	}

	public void setUsedQuantity(Integer usedQuantity) {
		this.usedQuantity = usedQuantity;
	}

	public Double getUsedAmount() {
		return usedAmount;
	}

	public void setUsedAmount(Double usedAmount) {
		this.usedAmount = usedAmount;
	}

	public Double getRemainingAmount() {
		return remainingAmount;
	}

	public void setRemainingAmount(Double remainingAmount) {
		this.remainingAmount = remainingAmount;
	}

	public List<ServiceAppointmentRes> getServiceAppointment() {
		return serviceAppointment;
	}

	public void setServiceAppointment(List<ServiceAppointmentRes> serviceAppointment) {
		this.serviceAppointment = serviceAppointment;
	}
}