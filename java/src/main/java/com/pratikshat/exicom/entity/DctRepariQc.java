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
public class DctRepariQc implements java.io.Serializable,OldPresist<DctRepariQc>{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	@ManyToOne(fetch=FetchType.LAZY)
	DctRepair repari;
	String heatRunStatus;
	String faultObservedInHeatRun;
	String reworkAfterFail;
	String finalStatus;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public DctRepair getRepari() {
		return repari;
	}
	public void setRepari(DctRepair repari) {
		this.repari = repari;
	}
	public String getHeatRunStatus() {
		return heatRunStatus;
	}
	public void setHeatRunStatus(String heatRunStatus) {
		this.heatRunStatus = heatRunStatus;
	}
	public String getFaultObservedInHeatRun() {
		return faultObservedInHeatRun;
	}
	public void setFaultObservedInHeatRun(String faultObservedInHeatRun) {
		this.faultObservedInHeatRun = faultObservedInHeatRun;
	}
	public String getReworkAfterFail() {
		return reworkAfterFail;
	}
	public void setReworkAfterFail(String reworkAfterFail) {
		this.reworkAfterFail = reworkAfterFail;
	}
	public String getFinalStatus() {
		return finalStatus;
	}
	public void setFinalStatus(String finalStatus) {
		this.finalStatus = finalStatus;
	}
	
	
	

	@jakarta.persistence.Transient transient DctRepariQc old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(DctRepariQc)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public DctRepariQc gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
