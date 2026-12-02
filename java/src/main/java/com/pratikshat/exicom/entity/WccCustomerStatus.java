package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import com.pratikshat.exicom.interceptor.ObjectAuditListener;

@Entity
@EntityListeners(ObjectAuditListener.class)
public class WccCustomerStatus implements Serializable,OldPresist<WccCustomerStatus> {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	
	public WccCustomerStatus() {}
	
	public WccCustomerStatus(Long id) {
		this.id=id;
	}
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	@jakarta.persistence.Transient transient WccCustomerStatus old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(WccCustomerStatus)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public WccCustomerStatus gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
