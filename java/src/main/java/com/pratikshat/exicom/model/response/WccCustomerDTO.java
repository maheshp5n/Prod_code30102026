package com.pratikshat.exicom.model.response;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.pratikshat.exicom.entity.WccCustomer;

public class WccCustomerDTO {

	Long id;
	
	String manualId;
	
	String poNumber;
	
    String customerName;
    String customerSapCode;
	
    String circleName;
    String circleSapCode;
	
	String activity;
	
	String ownerEmailId;
    String ownerName;
    
    String createdByEmailId;
    String createdByName;
    
    String lastModifiedByEmailId;
    String lastModifiedByName;
    
    Date createdDate;
    Date lastModifiedDate;
    
    Long statusId;
    String statusName;
    
    List<ServiceAppointmentResponse> itemList;
    
    
    public WccCustomerDTO toDto(WccCustomer wccCustomer) {
    	
    	WccCustomerDTO dto = new WccCustomerDTO();
    	
    	dto.setId(wccCustomer.getId());
    	dto.setManualId(wccCustomer.getManualId());
    	dto.setPoNumber(wccCustomer.getPoNumber());
    	
    	if(wccCustomer.getAccount()!=null) {
    		dto.setCustomerName(wccCustomer.getAccount().getName());
        	dto.setCustomerSapCode(wccCustomer.getAccount().getSapCustomerNumber());
    	}
    	
    	if(wccCustomer.getCircle()!=null) {
    		dto.setCircleName(wccCustomer.getCircle().getCircleName());
        	dto.setCircleSapCode(wccCustomer.getCircle().getSapCode());
    	}
    	
    	
    	dto.setActivity(wccCustomer.getActivity());
    	
    	if(wccCustomer.getOwner()!=null) {
    		dto.setOwnerEmailId(wccCustomer.getOwner().getEmailId());
    		
    		StringBuffer fullName = new StringBuffer();
    		if(wccCustomer.getOwner().getFirstName()!=null && !wccCustomer.getOwner().getFirstName().isEmpty()) {
    			fullName.append(wccCustomer.getOwner().getFirstName());
    		}
    		if(wccCustomer.getOwner().getMiddleName()!=null && !wccCustomer.getOwner().getMiddleName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(wccCustomer.getOwner().getMiddleName());
    		}
    		if(wccCustomer.getOwner().getLastName()!=null && !wccCustomer.getOwner().getLastName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(wccCustomer.getOwner().getLastName());
    		}
    		
        	dto.setOwnerName(fullName.toString());
    	}
    	
    	
    	if(wccCustomer.getCreatedBy()!=null) {
    		dto.setCreatedByEmailId(wccCustomer.getCreatedBy().getEmailId());
    		
    		StringBuffer fullName = new StringBuffer();
    		if(wccCustomer.getCreatedBy().getFirstName()!=null && !wccCustomer.getCreatedBy().getFirstName().isEmpty()) {
    			fullName.append(wccCustomer.getCreatedBy().getFirstName());
    		}
    		if(wccCustomer.getCreatedBy().getMiddleName()!=null && !wccCustomer.getCreatedBy().getMiddleName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(wccCustomer.getCreatedBy().getMiddleName());
    		}
    		if(wccCustomer.getCreatedBy().getLastName()!=null && !wccCustomer.getCreatedBy().getLastName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(wccCustomer.getCreatedBy().getLastName());
    		}
    		
    		dto.setCreatedByName(fullName.toString());
    	}
    	
    	
    	if(wccCustomer.getLastModifiedBy()!=null) {
    		dto.setLastModifiedByEmailId(wccCustomer.getLastModifiedBy().getEmailId());
    		
    		StringBuffer fullName = new StringBuffer();
    		if(wccCustomer.getLastModifiedBy().getFirstName()!=null && !wccCustomer.getLastModifiedBy().getFirstName().isEmpty()) {
    			fullName.append(wccCustomer.getLastModifiedBy().getFirstName());
    		}
    		if(wccCustomer.getLastModifiedBy().getMiddleName()!=null && !wccCustomer.getLastModifiedBy().getMiddleName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(wccCustomer.getLastModifiedBy().getMiddleName());
    		}
    		if(wccCustomer.getLastModifiedBy().getLastName()!=null && !wccCustomer.getLastModifiedBy().getLastName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(wccCustomer.getLastModifiedBy().getLastName());
    		}
    		
    		dto.setLastModifiedByName(fullName.toString());
    	}
    	
    	
    	
    	dto.setCreatedDate(wccCustomer.getCreatedDate());
    	dto.setLastModifiedDate(wccCustomer.getLastModifiedDate());
    	
    	if(wccCustomer.getStatus()!=null) {
    		dto.setStatusId(wccCustomer.getStatus().getId());
    		dto.setStatusName(wccCustomer.getStatus().getName());
    	}
    	
    	
    	return dto; 
    }


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getManualId() {
		return manualId;
	}


	public void setManualId(String manualId) {
		this.manualId = manualId;
	}


	public String getPoNumber() {
		return poNumber;
	}


	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}


	public String getCustomerName() {
		return customerName;
	}


	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}


	public String getCustomerSapCode() {
		return customerSapCode;
	}


	public void setCustomerSapCode(String customerSapCode) {
		this.customerSapCode = customerSapCode;
	}


	public String getCircleName() {
		return circleName;
	}


	public void setCircleName(String circleName) {
		this.circleName = circleName;
	}


	public String getCircleSapCode() {
		return circleSapCode;
	}


	public void setCircleSapCode(String circleSapCode) {
		this.circleSapCode = circleSapCode;
	}


	public String getActivity() {
		return activity;
	}


	public void setActivity(String activity) {
		this.activity = activity;
	}


	public String getOwnerEmailId() {
		return ownerEmailId;
	}


	public void setOwnerEmailId(String ownerEmailId) {
		this.ownerEmailId = ownerEmailId;
	}


	public String getOwnerName() {
		return ownerName;
	}


	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}


	public String getCreatedByEmailId() {
		return createdByEmailId;
	}


	public void setCreatedByEmailId(String createdByEmailId) {
		this.createdByEmailId = createdByEmailId;
	}


	public String getCreatedByName() {
		return createdByName;
	}


	public void setCreatedByName(String createdByName) {
		this.createdByName = createdByName;
	}


	public String getLastModifiedByEmailId() {
		return lastModifiedByEmailId;
	}


	public void setLastModifiedByEmailId(String lastModifiedByEmailId) {
		this.lastModifiedByEmailId = lastModifiedByEmailId;
	}


	public String getLastModifiedByName() {
		return lastModifiedByName;
	}


	public void setLastModifiedByName(String lastModifiedByName) {
		this.lastModifiedByName = lastModifiedByName;
	}


	public Date getCreatedDate() {
		return createdDate;
	}


	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}


	public Date getLastModifiedDate() {
		return lastModifiedDate;
	}


	public void setLastModifiedDate(Date lastModifiedDate) {
		this.lastModifiedDate = lastModifiedDate;
	}


	public List<ServiceAppointmentResponse> getItemList() {
		return itemList;
	}


	public void setItemList(List<ServiceAppointmentResponse> itemList) {
		this.itemList = itemList;
	}


	public Long getStatusId() {
		return statusId;
	}


	public void setStatusId(Long statusId) {
		this.statusId = statusId;
	}


	public String getStatusName() {
		return statusName;
	}


	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}
}
