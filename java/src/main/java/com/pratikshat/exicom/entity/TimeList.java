package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class TimeList implements java.io.Serializable,OldPresist<TimeList>{

	@Id
	String time;
	
	
	
	public TimeList() {
		
	}
	public TimeList(String time) {
		this.time = time;
	}
	
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	
	

	@jakarta.persistence.Transient transient TimeList old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(TimeList)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public TimeList gOld() {
		return old;
	}
	public String toString() {
			return ""+time;
	}
}
