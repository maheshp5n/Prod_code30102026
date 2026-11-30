package com.pratikshat.exicom.model.response;

public interface WccCustomer {

	String getManualId();

	Integer getTotalQuantity();

	Integer getUsedQuantity();

	Double getUsedAmount();

	Double getRemainingAmount();

	String getAppointmentNumber();

	String getCloseDate();

	String getCaseNumber();

	String getCustomerName();

	String getCaseType();

	String getCaseReason();

	String getCircleName();

	String getPoNumber();

	String getStatus();

}