package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class CasePriorityDetails implements java.io.Serializable,OldPresist<CasePriorityDetails>{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int CasePriorityId;
	String casePriorityName;
	boolean synced;
	
	public CasePriorityDetails() {}
	
	public CasePriorityDetails(int casePriorityId) {
		CasePriorityId = casePriorityId;
	}

	public int getCasePriorityId() {
		return CasePriorityId;
	}

	public void setCasePriorityId(int casePriorityId) {
		CasePriorityId = casePriorityId;
	}

	public String getCasePriorityName() {
		return casePriorityName;
	}

	public void setCasePriorityName(String casePriorityName) {
		this.casePriorityName = casePriorityName;
	}

	public boolean isSynced() {
		return synced;
	}

	public void setSynced(boolean synced) {
		this.synced = synced;
	}
	
	public String toString(){
		return String.valueOf(CasePriorityId);
	 }
	

	@jakarta.persistence.Transient transient CasePriorityDetails old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(CasePriorityDetails)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public CasePriorityDetails gOld() {
		return old;
	}}
