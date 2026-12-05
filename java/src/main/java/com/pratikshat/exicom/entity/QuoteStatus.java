package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class QuoteStatus implements java.io.Serializable,OldPresist<QuoteStatus>{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	String name;
	boolean synced;
	public QuoteStatus() {
		
	}
	
	public QuoteStatus(int id) {
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isSynced() {
		return synced;
	}

	public void setSynced(boolean synced) {
		this.synced = synced;
	}
	
	

	@jakarta.persistence.Transient transient QuoteStatus old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(QuoteStatus)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public QuoteStatus gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
