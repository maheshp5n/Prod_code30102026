package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class ContactDesignation implements java.io.Serializable,OldPresist<ContactDesignation>{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long designationId;
	String designationName;
	boolean synced;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="contact_type_id")
	ContactType contactType;
	
	public ContactDesignation() {
	}
	public ContactDesignation(long designationId) {
		this.designationId = designationId;
	}
	public long getDesignationId() {
		return designationId;
	}
	public void setDesignationId(long designationId) {
		this.designationId = designationId;
	}
	public String getDesignationName() {
		return designationName;
	}
	public void setDesignationName(String designationName) {
		this.designationName = designationName;
	}
	public boolean isSynced() {
		return synced;
	}
	public void setSynced(boolean synced) {
		this.synced = synced;
	}
	
	

	@jakarta.persistence.Transient transient ContactDesignation old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(ContactDesignation)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public ContactDesignation gOld() {
		return old;
	}
	public String toString() {
			return ""+designationId;
	}
}
