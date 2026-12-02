package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class OppertunityForecastCategory implements java.io.Serializable,OldPresist<OppertunityForecastCategory>{

	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	long oppertunityForecastCategoryId;
	
	String oppertunityForecastCategoryName;
	
	boolean synced;

	public OppertunityForecastCategory(long oppertunityForecastCategoryId) {
		this.oppertunityForecastCategoryId = oppertunityForecastCategoryId;
	}
	
	

	public OppertunityForecastCategory() {
	}



	public long getOppertunityForecastCategoryId() {
		return oppertunityForecastCategoryId;
	}

	public void setOppertunityForecastCategoryId(long oppertunityForecastCategoryId) {
		this.oppertunityForecastCategoryId = oppertunityForecastCategoryId;
	}

	public String getOppertunityForecastCategoryName() {
		return oppertunityForecastCategoryName;
	}

	public void setOppertunityForecastCategoryName(String oppertunityForecastCategoryName) {
		this.oppertunityForecastCategoryName = oppertunityForecastCategoryName;
	}



	public boolean isSynced() {
		return synced;
	}



	public void setSynced(boolean synced) {
		this.synced = synced;
	}
	
	


	@jakarta.persistence.Transient transient OppertunityForecastCategory old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(OppertunityForecastCategory)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public OppertunityForecastCategory gOld() {
		return old;
	}
	public String toString() {
			return ""+oppertunityForecastCategoryId;
	}
}
