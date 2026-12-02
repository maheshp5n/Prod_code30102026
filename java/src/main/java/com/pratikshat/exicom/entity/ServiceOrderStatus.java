package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class ServiceOrderStatus implements java.io.Serializable,OldPresist<ServiceOrderStatus>{
	@Id
	Integer id;
	String name;
	
	public ServiceOrderStatus() {}
	public ServiceOrderStatus(Integer id) {
		this.id=id;
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	

	@jakarta.persistence.Transient transient ServiceOrderStatus old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(ServiceOrderStatus)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public ServiceOrderStatus gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
