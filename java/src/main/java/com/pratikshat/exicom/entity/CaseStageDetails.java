package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class CaseStageDetails implements java.io.Serializable,OldPresist<CaseStageDetails>{
	@Id
	@GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	int id;
	
	String caseStageName;
	
	@ManyToOne(fetch = FetchType.LAZY)
	CaseStatusDetails caseStatus;
	
	@ManyToOne(fetch = FetchType.LAZY)
	BusinessDomain division;
	
	boolean synced;
	
	public CaseStageDetails() {}
	
	
	
	public CaseStageDetails(int id) {
		this.id = id;
	}



	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	/**
	 * @return the caseStageName
	 */
	public String getCaseStageName() {
		return caseStageName;
	}
	/**
	 * @param caseStageName the caseStageName to set
	 */
	public void setCaseStageName(String caseStageName) {
		this.caseStageName = caseStageName;
	}
	public CaseStatusDetails getCaseStatus() {
		return caseStatus;
	}
	public void setCaseStatus(CaseStatusDetails caseStatus) {
		this.caseStatus = caseStatus;
	}
	


	public BusinessDomain getDivision() {
		return division;
	}



	public void setDivision(BusinessDomain division) {
		this.division = division;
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

	@jakarta.persistence.Transient transient CaseStageDetails old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(CaseStageDetails)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public CaseStageDetails gOld() {
		return old;
	}}
