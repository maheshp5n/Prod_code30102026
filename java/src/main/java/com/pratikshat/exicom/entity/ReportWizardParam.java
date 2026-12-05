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
import jakarta.persistence.Transient;

import org.apache.commons.lang.SerializationUtils;

import com.pratikshat.exicom.interceptor.ObjectAuditListener;

@Entity
@EntityListeners(ObjectAuditListener.class)
public class ReportWizardParam implements Serializable, OldPresist<ReportWizardParam> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	@ManyToOne(fetch=FetchType.LAZY)
	ReportWizard reportWizard;
	
	String paramIdentifier;
	String paramDisplay;
	String paramType;
	
	@Transient transient ReportWizardParam old;
	
	@Override
	@PostLoad
	public void old() {
		old=(ReportWizardParam)SerializationUtils.clone(this);
	}

	@Override
	public ReportWizardParam gOld() {
		
		return old;
	}

	public ReportWizardParam() {}
	public ReportWizardParam(Long id) {
		this.id=id;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ReportWizard getReportWizard() {
		return reportWizard;
	}

	public void setReportWizard(ReportWizard reportWizard) {
		this.reportWizard = reportWizard;
	}

	public String getParamIdentifier() {
		return paramIdentifier;
	}

	public void setParamIdentifier(String paramIdentifier) {
		this.paramIdentifier = paramIdentifier;
	}

	public String getParamDisplay() {
		return paramDisplay;
	}

	public void setParamDisplay(String paramDisplay) {
		this.paramDisplay = paramDisplay;
	}

	public String getParamType() {
		return paramType;
	}

	public void setParamType(String paramType) {
		this.paramType = paramType;
	}

}
