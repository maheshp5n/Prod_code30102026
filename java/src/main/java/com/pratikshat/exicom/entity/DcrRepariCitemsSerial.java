package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class DcrRepariCitemsSerial implements java.io.Serializable,OldPresist<DcrRepariCitemsSerial>{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	@ManyToOne(fetch=FetchType.LAZY)
	DctRepairItemConsumed items;
	String serialNumber;
	
	public DcrRepariCitemsSerial() {}
	public DcrRepariCitemsSerial(Long id) {
		this.id=id;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public DctRepairItemConsumed getItems() {
		return items;
	}
	public void setItems(DctRepairItemConsumed items) {
		this.items = items;
	}
	public String getSerialNumber() {
		return serialNumber;
	}
	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}
	
	

	@jakarta.persistence.Transient transient DcrRepariCitemsSerial old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(DcrRepariCitemsSerial)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public DcrRepariCitemsSerial gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
