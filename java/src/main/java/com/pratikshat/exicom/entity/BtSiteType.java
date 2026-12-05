package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import com.pratikshat.exicom.interceptor.ObjectAuditListener;

@Entity
@EntityListeners(ObjectAuditListener.class)
public class BtSiteType implements java.io.Serializable,OldPresist<BtSiteType>{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String typeName;
	private boolean activation;
	@ManyToOne
	private BusinessDomain bussinessDomain;
	

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public BusinessDomain getBussinessDomain() {
		return bussinessDomain;
	}

	public void setBussinessDomain(BusinessDomain bussinessDomain) {
		this.bussinessDomain = bussinessDomain;
	}

	public boolean isActivation() {
		return activation;
	}

	public void setActivation(boolean activation) {
		this.activation = activation;
	}

	@jakarta.persistence.Transient transient BtSiteType old;
	@Override
	public void old() {
		old=(BtSiteType)org.apache.commons.lang.SerializationUtils.clone(this);
	}

	@Override
	public BtSiteType gOld() {
		// TODO Auto-generated method stub
		return old;
	}

}