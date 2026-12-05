package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.CascadeType;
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
public class BtCaseProblemReported implements Serializable, OldPresist<BtCaseProblemReported>{

		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		long probleReportedId;
		String problemName;
		@ManyToOne(cascade = CascadeType.MERGE)
		BtCase caseDetails;
		boolean synced;

		public BtCaseProblemReported() {
		}
		
		public BtCaseProblemReported(long probleReportedId, String problemName) {
			this.probleReportedId = probleReportedId;
			this.problemName = problemName;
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
		public BtCase getCaseDetails() {
			return caseDetails;
		}
		public void setCaseDetails(BtCase caseDetails) {
			this.caseDetails = caseDetails;
		}
		public boolean isSynced() {
			return synced;
		}
		public void setSynced(boolean synced) {
			this.synced = synced;
		}
	@Transient transient BtCaseProblemReported old;
	
	@PostLoad
	@Override
	public void old() {
		old=(BtCaseProblemReported) SerializationUtils.clone(this);
		
	}
	@Override
	public BtCaseProblemReported gOld() {
		
		return old;
	}

}
