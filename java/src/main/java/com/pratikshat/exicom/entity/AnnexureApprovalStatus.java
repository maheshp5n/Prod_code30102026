package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class AnnexureApprovalStatus implements java.io.Serializable,OldPresist<AnnexureApprovalStatus>{

	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	int id;
	String name;
	boolean synced;
	
	public AnnexureApprovalStatus() {
		
	}
	
	public AnnexureApprovalStatus(int id) {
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
	public String toString() {
		return String.valueOf(id);
	}
	

	@jakarta.persistence.Transient transient AnnexureApprovalStatus old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(AnnexureApprovalStatus)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public AnnexureApprovalStatus gOld() {
		return old;
	}}
