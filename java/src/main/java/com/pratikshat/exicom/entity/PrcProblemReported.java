package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PostLoad;
import jakarta.persistence.Transient;

import org.apache.commons.lang.SerializationUtils;

import com.pratikshat.exicom.interceptor.ObjectAuditListener;

@Entity
@EntityListeners(ObjectAuditListener.class)
public class PrcProblemReported implements java.io.Serializable,OldPresist<PrcProblemReported> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long probleReportedId;
	String problemName;
	@ManyToOne(fetch=FetchType.LAZY)
	PreRegistrationCases preRegistrationCases;
	
	public PrcProblemReported() {}
	
	public PrcProblemReported(long problemReportedId) {
		this.probleReportedId=problemReportedId;
	}
	
	public PrcProblemReported(long problemReportedId,String problemName) {
		this.probleReportedId=problemReportedId;
		this.problemName=problemName;
	}

	public long getProbleReportedId() {
		return probleReportedId;
	}

	public void setProbleReportedId(long probleReportedId) {
		this.probleReportedId = probleReportedId;
	}

	public String getProblemName() {
		return problemName;
	}

	public void setProblemName(String problemName) {
		this.problemName = problemName;
	}

	public PreRegistrationCases getPreRegistrationCases() {
		return preRegistrationCases;
	}

	public void setPreRegistrationCases(PreRegistrationCases preRegistrationCases) {
		this.preRegistrationCases = preRegistrationCases;
	}
	
	@Transient transient PrcProblemReported old;
	@Override
	@PostLoad
	public void old() {
		old=(PrcProblemReported)SerializationUtils.clone(this);
	}
	@Override
	public PrcProblemReported gOld() {
		// TODO Auto-generated method stub
		return old;
	}
	
}
