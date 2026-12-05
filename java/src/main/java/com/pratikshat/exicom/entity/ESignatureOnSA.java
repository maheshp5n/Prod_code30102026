package com.pratikshat.exicom.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class ESignatureOnSA implements java.io.Serializable,OldPresist<ESignatureOnSA>{

	@Id
	@OneToOne(fetch=FetchType.LAZY)
	ServiceAppointment id;
	
	@Column(columnDefinition="TEXT")
	String eSignature;
	
	Date createdDate;
	
	Date modifiedDate;
	
	
	public ServiceAppointment getId() {
		return id;
	}
	public void setId(ServiceAppointment id) {
		this.id = id;
	}
	public String geteSignature() {
		return eSignature;
	}
	public void seteSignature(String eSignature) {
		this.eSignature = eSignature;
	}
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	
	public Date getModifiedDate() {
		return modifiedDate;
	}
	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}


	@jakarta.persistence.Transient transient ESignatureOnSA old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(ESignatureOnSA)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	
	
	@Override
	public ESignatureOnSA gOld() {
		return old;
	}

}
