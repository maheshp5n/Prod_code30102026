package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class ClaimStatus implements java.io.Serializable,OldPresist<ClaimStatus>{

	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	long claimStatusId;
	
	String claimStatusName;
	
	boolean synced;

	public ClaimStatus() {
	}

	public ClaimStatus(long claimStatusId) {
		this.claimStatusId = claimStatusId;
	}

	public long getClaimStatusId() {
		return claimStatusId;
	}

	public void setClaimStatusId(long claimStatusId) {
		this.claimStatusId = claimStatusId;
	}

	public String getClaimStatusName() {
		return claimStatusName;
	}

	public void setClaimStatusName(String claimStatusName) {
		this.claimStatusName = claimStatusName;
	}

	public boolean isSynced() {
		return synced;
	}

	public void setSynced(boolean synced) {
		this.synced = synced;
	}
	
	
	@jakarta.persistence.Transient transient ClaimStatus old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(ClaimStatus)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public ClaimStatus gOld() {
		return old;
	}
	public String toString() {
			return ""+claimStatusId;
	}
}
