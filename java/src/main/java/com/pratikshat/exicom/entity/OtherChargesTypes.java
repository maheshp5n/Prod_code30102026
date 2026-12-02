package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class OtherChargesTypes implements java.io.Serializable,OldPresist<OtherChargesTypes>{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	String name;
	boolean synced;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JsonIgnore
	BusinessDomain businessDoamin;

	public OtherChargesTypes() {
		
	}

	public OtherChargesTypes(int id) {
		
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isSynced() {
		return synced;
	}

	public void setSynced(boolean synced) {
		this.synced = synced;
	}

	public BusinessDomain getBusinessDoamin() {
		return businessDoamin;
	}

	public void setBusinessDoamin(BusinessDomain businessDoamin) {
		this.businessDoamin = businessDoamin;
	}
	
	
	

	@jakarta.persistence.Transient transient OtherChargesTypes old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(OtherChargesTypes)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public OtherChargesTypes gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
