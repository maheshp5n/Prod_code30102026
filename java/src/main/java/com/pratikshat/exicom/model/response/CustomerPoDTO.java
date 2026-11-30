package com.pratikshat.exicom.model.response;

import java.time.LocalDate;
import java.util.Date;

import com.pratikshat.exicom.entity.CustomerPo;

public class CustomerPoDTO {

	Long id;
	
	String poNumber;
	
	LocalDate poDate;
	
	LocalDate poValidityDate;
	
    String customerName;
    String customerSapCode;
	

    String circleName;
    String circleSapCode;
	
	String activity;
	
	String itemDescription;
	
	Double ratePerUnit;
	
	Integer totalQuantity;
	Integer consumedQuantity;
	Integer remainingQuantity;
	
	Double totalAmount;
	Double consumedAmount;
	Double remainingAmount;
	
	String siteId;
	
	String remark;
	
    String ownerEmailId;
    String ownerName;
    
    String createdByEmailId;
    String createdByName;
    
    String lastModifiedByEmailId;
    String lastModifiedByName;
    
    Date createdDate;
    Date lastModifiedDate;
    
    public CustomerPoDTO(){}
    
    public CustomerPoDTO toDto(CustomerPo customerPo) {
    	
    	CustomerPoDTO dto = new CustomerPoDTO();
    	
    	dto.setId(customerPo.getId());
    	dto.setPoNumber(customerPo.getPoNumber());
    	dto.setPoDate(customerPo.getPoDate());
    	dto.setPoValidityDate(customerPo.getPoValidityDate());
    	
    	if(customerPo.getAccount()!=null) {
    		dto.setCustomerName(customerPo.getAccount().getName());
        	dto.setCustomerSapCode(customerPo.getAccount().getSapCustomerNumber());
    	}
    	
    	if(customerPo.getCircle()!=null) {
    		dto.setCircleName(customerPo.getCircle().getCircleName());
        	dto.setCircleSapCode(customerPo.getCircle().getSapCode());
    	}
    	
    	
    	dto.setActivity(customerPo.getActivity());
    	dto.setItemDescription(customerPo.getItemDescription());
    	
    	dto.setRatePerUnit(customerPo.getRatePerUnit());
    	
    	dto.setTotalQuantity(customerPo.getTotalQuantity());
    	dto.setConsumedQuantity(customerPo.getConsumedQuantity());
    	dto.setRemainingQuantity(customerPo.getRemainingQuantity());
    	
    	dto.setTotalAmount(customerPo.getTotalAmount());
    	dto.setConsumedAmount(customerPo.getConsumedAmount());
    	dto.setRemainingAmount(customerPo.getRemainingAmount());
    	
    	dto.setSiteId(customerPo.getSiteId());
    	dto.setRemark(customerPo.getRemark());
    	
    	if(customerPo.getOwner()!=null) {
    		dto.setOwnerEmailId(customerPo.getOwner().getEmailId());
    		
    		StringBuffer fullName = new StringBuffer();
    		if(customerPo.getOwner().getFirstName()!=null && !customerPo.getOwner().getFirstName().isEmpty()) {
    			fullName.append(customerPo.getOwner().getFirstName());
    		}
    		if(customerPo.getOwner().getMiddleName()!=null && !customerPo.getOwner().getMiddleName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(customerPo.getOwner().getMiddleName());
    		}
    		if(customerPo.getOwner().getLastName()!=null && !customerPo.getOwner().getLastName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(customerPo.getOwner().getLastName());
    		}
    		
        	dto.setOwnerName(fullName.toString());
    	}
    	
    	
    	if(customerPo.getCreatedBy()!=null) {
    		dto.setCreatedByEmailId(customerPo.getCreatedBy().getEmailId());
    		
    		StringBuffer fullName = new StringBuffer();
    		if(customerPo.getCreatedBy().getFirstName()!=null && !customerPo.getCreatedBy().getFirstName().isEmpty()) {
    			fullName.append(customerPo.getCreatedBy().getFirstName());
    		}
    		if(customerPo.getCreatedBy().getMiddleName()!=null && !customerPo.getCreatedBy().getMiddleName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(customerPo.getCreatedBy().getMiddleName());
    		}
    		if(customerPo.getCreatedBy().getLastName()!=null && !customerPo.getCreatedBy().getLastName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(customerPo.getCreatedBy().getLastName());
    		}
    		
    		dto.setCreatedByName(fullName.toString());
    	}
    	
    	
    	if(customerPo.getLastModifiedBy()!=null) {
    		dto.setLastModifiedByEmailId(customerPo.getLastModifiedBy().getEmailId());
    		
    		StringBuffer fullName = new StringBuffer();
    		if(customerPo.getLastModifiedBy().getFirstName()!=null && !customerPo.getLastModifiedBy().getFirstName().isEmpty()) {
    			fullName.append(customerPo.getLastModifiedBy().getFirstName());
    		}
    		if(customerPo.getLastModifiedBy().getMiddleName()!=null && !customerPo.getLastModifiedBy().getMiddleName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(customerPo.getLastModifiedBy().getMiddleName());
    		}
    		if(customerPo.getLastModifiedBy().getLastName()!=null && !customerPo.getLastModifiedBy().getLastName().isEmpty()) {
    			fullName.append(" ");
    			fullName.append(customerPo.getLastModifiedBy().getLastName());
    		}
    		
    		dto.setLastModifiedByName(fullName.toString());
    	}
    	
    	
    	
    	dto.setCreatedDate(customerPo.getCreatedDate());
    	dto.setLastModifiedDate(customerPo.getLastModifiedDate());
    	
    	
    	return dto; 
    }
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getPoNumber() {
		return poNumber;
	}
	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}
	public LocalDate getPoDate() {
		return poDate;
	}
	public void setPoDate(LocalDate poDate) {
		this.poDate = poDate;
	}
	public LocalDate getPoValidityDate() {
		return poValidityDate;
	}
	public void setPoValidityDate(LocalDate poValidityDate) {
		this.poValidityDate = poValidityDate;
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
	public String getItemDescription() {
		return itemDescription;
	}
	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}
	public Double getRatePerUnit() {
		return ratePerUnit;
	}
	public void setRatePerUnit(Double ratePerUnit) {
		this.ratePerUnit = ratePerUnit;
	}
	public Integer getTotalQuantity() {
		return totalQuantity;
	}
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}
	public Integer getConsumedQuantity() {
		return consumedQuantity;
	}
	public void setConsumedQuantity(Integer consumedQuantity) {
		this.consumedQuantity = consumedQuantity;
	}
	public Integer getRemainingQuantity() {
		return remainingQuantity;
	}
	public void setRemainingQuantity(Integer remainingQuantity) {
		this.remainingQuantity = remainingQuantity;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Double getConsumedAmount() {
		return consumedAmount;
	}
	public void setConsumedAmount(Double consumedAmount) {
		this.consumedAmount = consumedAmount;
	}
	public Double getRemainingAmount() {
		return remainingAmount;
	}
	public void setRemainingAmount(Double remainingAmount) {
		this.remainingAmount = remainingAmount;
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
    
    
    
}
