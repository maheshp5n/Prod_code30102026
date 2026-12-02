package com.pratikshat.exicom.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PostLoad;

import org.apache.commons.lang.SerializationUtils;

import com.pratikshat.exicom.interceptor.ObjectAuditListener;


@Entity
@EntityListeners(ObjectAuditListener.class)
public class BtSiteStatus implements java.io.Serializable,OldPresist<BtSiteStatus> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private boolean activation;

	@ManyToOne
	private BusinessDomain bussinessDomain;
	
	public int getId() {
		return id;
	}
	public boolean isActivation() {
		return activation;
	}

	public void setActivation(boolean activation) {
		this.activation = activation;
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

	public BusinessDomain getBussinessDomain() {
		return bussinessDomain;
	}

	public void setBussinessDomain(BusinessDomain bussinessDomain) {
		this.bussinessDomain = bussinessDomain;
	}

	@jakarta.persistence.Transient transient BtSiteStatus old;
	@Override
	@PostLoad
	public void old() {
		old=(BtSiteStatus) SerializationUtils.clone(this);
		
	}

	@Override
	public BtSiteStatus gOld() {
		// TODO Auto-generated method stub
		return old;
	}

}