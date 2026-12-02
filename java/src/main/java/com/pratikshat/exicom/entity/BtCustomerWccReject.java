package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
@EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class BtCustomerWccReject implements java.io.Serializable, OldPresist<BtCustomerWccReject> {
	
	@Id
	@GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	int id;
	String wccCustomerRejectList;
	
	
	

	public BtCustomerWccReject(int id) {
		this.id = id;
	}
	public BtCustomerWccReject() {}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getWccCustomerRejectList() {
		return wccCustomerRejectList;
	}

	public void setWccCustomerRejectList(String wccCustomerRejectList) {
		this.wccCustomerRejectList = wccCustomerRejectList;
	}


	@jakarta.persistence.Transient transient BtCustomerWccReject old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		this.old=(BtCustomerWccReject)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public BtCustomerWccReject gOld() {
		return this.old;
	}


	public String toString() {
		return String.valueOf(id);
	}
}
