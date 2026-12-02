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
public class MailLogAttachements implements java.io.Serializable,OldPresist<MailLogAttachements>{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	@ManyToOne(fetch=FetchType.LAZY)
	MailLog mailLog;
	String filepath;
	
	public MailLogAttachements() {}
	
	public MailLogAttachements(Long id) {
		this.id=id;
	}
	
	public MailLogAttachements(MailLog mailLog, String filepath) {
		this.mailLog = mailLog;
		this.filepath = filepath;
	}



	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public MailLog getMailLog() {
		return mailLog;
	}
	public void setMailLog(MailLog mailLog) {
		this.mailLog = mailLog;
	}
	public String getFilepath() {
		return filepath;
	}
	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}
	

	@jakarta.persistence.Transient transient MailLogAttachements old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(MailLogAttachements)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public MailLogAttachements gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
