package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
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
public class BtCaseExpectedProblems  implements java.io.Serializable,OldPresist<BtCaseExpectedProblems>{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	String problemName;
	
	boolean synced;
	
	@ManyToOne
	BtProblemMaster btProblemMaster;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getProblemName() {
		return problemName;
	}

	public void setProblemName(String problemName) {
		this.problemName = problemName;
	}

	public boolean isSynced() {
		return synced;
	}

	public void setSynced(boolean synced) {
		this.synced = synced;
	}

	public BtProblemMaster getBtProblemMaster() {
		return btProblemMaster;
	}

	public void setBtProblemMaster(BtProblemMaster btProblemMaster) {
		this.btProblemMaster = btProblemMaster;
	}

	@Transient transient BtCaseExpectedProblems old;
	@PostLoad
	@Override
	public void old() {
		old=(BtCaseExpectedProblems) SerializationUtils.clone(this);
		
	}

	@Override
	public BtCaseExpectedProblems gOld() {
		return old;
	}

}
