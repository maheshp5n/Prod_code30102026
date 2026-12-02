package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class BtWccCustomStatus implements java.io.Serializable,OldPresist<BtWccCustomStatus>{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String status;

	public BtWccCustomStatus() {
		
	}
	public BtWccCustomStatus(int id) {
		this.id=id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}


	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String toString() {
		return String.valueOf(id);
	}

	@jakarta.persistence.Transient transient BtWccCustomStatus old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		this.old=(BtWccCustomStatus)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public BtWccCustomStatus gOld() {
		return this.old;
	}
	

}
