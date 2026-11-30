package com.pratikshat.exicom.model.request;

import java.util.List;

public class WccCustomerEditRequest {
	
	Long id;
	
	List<Long> serviceAppointmentList;
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public List<Long> getServiceAppointmentList() {
		return serviceAppointmentList;
	}

	public void setServiceAppointmentList(List<Long> serviceAppointmentList) {
		this.serviceAppointmentList = serviceAppointmentList;
	}

}
