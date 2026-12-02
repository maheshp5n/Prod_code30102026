package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class UserSummaryPageFilterPin implements java.io.Serializable,OldPresist<UserSummaryPageFilterPin>{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	@ManyToOne(fetch=FetchType.LAZY)
	EmployeeDetails user;
	
	@ManyToOne(fetch=FetchType.LAZY)
	UserSummaryPageFilter filter;
	
	boolean pind;
	
	public UserSummaryPageFilterPin() {}
	public UserSummaryPageFilterPin(Long id) {
		this.id=id;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public EmployeeDetails getUser() {
		return user;
	}

	public void setUser(EmployeeDetails user) {
		this.user = user;
	}

	public UserSummaryPageFilter getFilter() {
		return filter;
	}

	public void setFilter(UserSummaryPageFilter filter) {
		this.filter = filter;
	}

	public boolean isPind() {
		return pind;
	}

	public void setPind(boolean pind) {
		this.pind = pind;
	}
	
	

	@jakarta.persistence.Transient transient UserSummaryPageFilterPin old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(UserSummaryPageFilterPin)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public UserSummaryPageFilterPin gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
