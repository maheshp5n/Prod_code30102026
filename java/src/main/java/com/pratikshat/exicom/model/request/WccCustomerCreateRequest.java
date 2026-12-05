package com.pratikshat.exicom.model.request;

import java.util.List;

public class WccCustomerCreateRequest {

	String poNumber;
	
	String circle;
	
	String account;
	
	String activity;
	
	List<Long> serviceAppointmentList;

	public String getPoNumber() {
		return poNumber;
	}

	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}

	public String getCircle() {
		return circle;
	}

	public void setCircle(String circle) {
		this.circle = circle;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getActivity() {
		return activity;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public List<Long> getServiceAppointmentList() {
		return serviceAppointmentList;
	}

	public void setServiceAppointmentList(List<Long> serviceAppointmentList) {
		this.serviceAppointmentList = serviceAppointmentList;
	}
}
