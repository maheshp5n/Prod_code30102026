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
public class BtSolutionImpartedProblem implements Serializable, OldPresist<BtSolutionImpartedProblem>{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String	solutionName;
	@ManyToOne(fetch = FetchType.LAZY)
	private  BtSchUseOnlyDetails btSchUseOnlyDetails;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getSolutionName() {
		return solutionName;
	}
	public void setSolutionName(String solutionName) {
		this.solutionName = solutionName;
	}
	public BtSchUseOnlyDetails getBtSchUseOnlyDetails() {
		return btSchUseOnlyDetails;
	}
	public void setBtSchUseOnlyDetails(BtSchUseOnlyDetails btSchUseOnlyDetails) {
		this.btSchUseOnlyDetails = btSchUseOnlyDetails;
	}
	
	
	@Transient transient BtSolutionImpartedProblem old;
	
	@PostLoad
	@Override
	public void old() {
		old=(BtSolutionImpartedProblem) SerializationUtils.clone(this);
		
	}
	@Override
	public BtSolutionImpartedProblem gOld() {
		
		return old;
	}
	

}
