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
public class ReportWizardExecuter implements Serializable, OldPresist<ReportWizardExecuter>{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	@ManyToOne(fetch=FetchType.LAZY)
	ReportWizard reportWizard;
	
	String executerType;
	String executer;
	
	@Transient transient ReportWizardExecuter old;
	
	@Override
	@PostLoad
	public void old() {
		old=(ReportWizardExecuter)SerializationUtils.clone(this);
	}
	@Override
	public ReportWizardExecuter gOld() {
		// TODO Auto-generated method stub
		return old;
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
	public String getExecuterType() {
		return executerType;
	}
	public void setExecuterType(String executerType) {
		this.executerType = executerType;
	}
	public String getExecuter() {
		return executer;
	}
	public void setExecuter(String executer) {
		this.executer = executer;
	}
	
	
	
}
