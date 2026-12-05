package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;

import org.apache.commons.lang3.SerializationUtils;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.pratikshat.exicom.interceptor.ObjectAuditListener;

@Entity
@EntityListeners({AuditingEntityListener.class , ObjectAuditListener.class})
public class WccCustomer extends Auditable<EmployeeDetails> implements Serializable,OldPresist<WccCustomer>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	String manualId;
	
	String poNumber;
	
	@ManyToOne(fetch=FetchType.LAZY)
    Accounts account;
	
	@ManyToOne(fetch=FetchType.LAZY)
    CircleDetails circle;
	
	String activity;
	
	@ManyToOne(fetch = FetchType.LAZY)
	WccCustomerStatus status;
	
	
	@ManyToOne(fetch = FetchType.LAZY)
    EmployeeDetails owner;
	
	long seqNo;
	
	@Transient transient WccCustomer old;
	
	@Override
	public void old() {
		// TODO Auto-generated method stub
		this.old=(WccCustomer)SerializationUtils.clone(this);
	}

	@Override
	public WccCustomer gOld() {
		// TODO Auto-generated method stub
		return this.old;
	}

	@Override
	public Long getId() {
		// TODO Auto-generated method stub
		return this.id;
	}

	@Override
	public void setId(Long id) {
		// TODO Auto-generated method stub
		this.id=id;
	}

	@Override
	public EmployeeDetails getOwner() {
		// TODO Auto-generated method stub
		return this.owner;
	}

	@Override
	public void setOwner(EmployeeDetails u) {
		// TODO Auto-generated method stub
		this.owner=u;
	}

	@Override
	public String getManualId() {
		// TODO Auto-generated method stub
		return this.manualId;
	}

	@Override
	public void setManualId(String manualId) {
		// TODO Auto-generated method stub
		this.manualId=manualId;
	}

	public String getPoNumber() {
		return poNumber;
	}

	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}

	public Accounts getAccount() {
		return account;
	}

	public void setAccount(Accounts account) {
		this.account = account;
	}

	public CircleDetails getCircle() {
		return circle;
	}

	public void setCircle(CircleDetails circle) {
		this.circle = circle;
	}

	public String getActivity() {
		return activity;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public long getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(long seqNo) {
		this.seqNo = seqNo;
	}

	public WccCustomerStatus getStatus() {
		return status;
	}

	public void setStatus(WccCustomerStatus status) {
		this.status = status;
	}
	
}
