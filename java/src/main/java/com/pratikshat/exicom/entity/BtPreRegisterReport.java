package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PostLoad;

import org.apache.commons.lang.SerializationUtils;
import org.springframework.data.annotation.Transient;

import com.pratikshat.exicom.interceptor.ObjectAuditListener;

@Entity
@EntityListeners(ObjectAuditListener.class)
public class BtPreRegisterReport implements Serializable, OldPresist<BtPreRegisterReport>{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long probleReportedId;
	String problemName;
	@ManyToOne(fetch=FetchType.LAZY)
	BtPreRegistrationCases preRegistrationCases;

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

	public BtPreRegistrationCases getPreRegistrationCases() {
		return preRegistrationCases;
	}

	public void setPreRegistrationCases(BtPreRegistrationCases preRegistrationCases) {
		this.preRegistrationCases = preRegistrationCases;
	}

	@Transient transient BtPreRegisterReport old;
	
	@PostLoad
	@Override
	public void old() {
		old=(BtPreRegisterReport) SerializationUtils.clone(this);
		
	}

	@Override
	public BtPreRegisterReport gOld() {
		// TODO Auto-generated method stub
		return old;
	}

}
