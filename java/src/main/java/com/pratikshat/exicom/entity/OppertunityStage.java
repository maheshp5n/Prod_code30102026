package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class OppertunityStage implements java.io.Serializable,OldPresist<OppertunityStage>{

	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	long oppertunityStageId;
	
	String oppertunityStageName;
	
	boolean synced;

	public OppertunityStage(long oppertunityStageId) {
		this.oppertunityStageId = oppertunityStageId;
	}
	
	public OppertunityStage() {
	}

	public long getOppertunityStageId() {
		return oppertunityStageId;
	}

	public void setOppertunityStageId(long oppertunityStageId) {
		this.oppertunityStageId = oppertunityStageId;
	}

	public String getOppertunityStageName() {
		return oppertunityStageName;
	}

	public void setOppertunityStageName(String oppertunityStageName) {
		this.oppertunityStageName = oppertunityStageName;
	}

	public boolean isSynced() {
		return synced;
	}

	public void setSynced(boolean synced) {
		this.synced = synced;
	}
	
	

	@jakarta.persistence.Transient transient OppertunityStage old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(OppertunityStage)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public OppertunityStage gOld() {
		return old;
	}
	public String toString() {
			return ""+oppertunityStageId;
	}
}
