package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class ServiceAppointmentStatus implements java.io.Serializable,OldPresist<ServiceAppointmentStatus>{
	
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	long statusId;
	
	String statusName;
	boolean synced;
	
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
	
	public ServiceAppointmentStatus(long statusId) {
		this.statusId = statusId;
	}
	
	
	public ServiceAppointmentStatus() {
	}
	public boolean isSynced() {
		return synced;
	}
	public void setSynced(boolean synced) {
		this.synced = synced;
	}


	@jakarta.persistence.Transient transient ServiceAppointmentStatus old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(ServiceAppointmentStatus)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public ServiceAppointmentStatus gOld() {
		return old;
	}
	public String toString() {
			return ""+statusId;
	}
}
