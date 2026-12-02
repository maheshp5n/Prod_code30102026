package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class ModeOfTravel implements java.io.Serializable,OldPresist<ModeOfTravel>{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	String name;
	boolean synced;
	public ModeOfTravel() {
		
	}
	public ModeOfTravel(int id) {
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
	
	

	@jakarta.persistence.Transient transient ModeOfTravel old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(ModeOfTravel)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public ModeOfTravel gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
