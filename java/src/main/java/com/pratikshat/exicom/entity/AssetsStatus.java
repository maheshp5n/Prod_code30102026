package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class AssetsStatus implements java.io.Serializable,OldPresist<AssetsStatus>{
	@Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	int assetsStatusId;
	String assetsStatusName;
	boolean synced;
	
	public AssetsStatus() {}
	
	

	public AssetsStatus(int assetsStatusId) {
		this.assetsStatusId = assetsStatusId;
	}



	public int getAssetsStatusId() {
		return assetsStatusId;
	}

	public void setAssetsStatusId(int assetsStatusId) {
		this.assetsStatusId = assetsStatusId;
	}

	public String getAssetsStatusName() {
		return assetsStatusName;
	}

	public void setAssetsStatusName(String assetsStatusName) {
		this.assetsStatusName = assetsStatusName;
	}

	public boolean isSynced() {
		return synced;
	}

	public void setSynced(boolean synced) {
		this.synced = synced;
	}


	@Override
	public String toString() {
		return ""+ assetsStatusId;
	}
	
	

	@jakarta.persistence.Transient transient AssetsStatus old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(AssetsStatus)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public AssetsStatus gOld() {
		return old;
	}}
