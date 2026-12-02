package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class DeliveryChallanStatus implements java.io.Serializable,OldPresist<DeliveryChallanStatus>{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long statusId;
	String statusName;
	boolean synced;
	
	public DeliveryChallanStatus(long statusId) {
		this.statusId = statusId;
	}

	public DeliveryChallanStatus() {
	}


	public long getStatusId() {
		return statusId;
	}

	public void setStatusId(long statusId) {
		this.statusId = statusId;
	}

	public String getStatusName() {
		return statusName;
	}
	
	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}
	
	public boolean isSynced() {
		return synced;
	}

	public void setSynced(boolean synced) {
		this.synced = synced;
	}

	
	

	@jakarta.persistence.Transient transient DeliveryChallanStatus old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(DeliveryChallanStatus)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public DeliveryChallanStatus gOld() {
		return old;
	}
	public String toString() {
			return ""+statusId;
	}
}
