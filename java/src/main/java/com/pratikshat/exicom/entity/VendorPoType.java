package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class VendorPoType implements java.io.Serializable,OldPresist<VendorPoType>{
	@Id
	Integer id;
	String name;
	
	public VendorPoType() {}
	public VendorPoType(Integer id) {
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
	
	

	@jakarta.persistence.Transient transient VendorPoType old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(VendorPoType)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public VendorPoType gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
