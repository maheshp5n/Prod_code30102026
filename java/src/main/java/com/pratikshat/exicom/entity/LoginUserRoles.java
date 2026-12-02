package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import org.springframework.security.core.GrantedAuthority;

import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class LoginUserRoles implements GrantedAuthority,java.io.Serializable,OldPresist<LoginUserRoles>{

	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long id;
	String authority;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="login_username")
	LoginUser loginUser;
	
	public LoginUserRoles() {}
	public LoginUserRoles(String authority,LoginUser loginUser) {
		this.authority=authority;
		this.loginUser=loginUser;
	}
	@Override
	public String getAuthority() {
		
		return authority;
	}

	/**
	 * @return the loginUser
	 */
	public LoginUser getLoginUser() {
		return loginUser;
	}

	/**
	 * @param loginUser the loginUser to set
	 */
	public void setLoginUser(LoginUser loginUser) {
		this.loginUser = loginUser;
	}

	/**
	 * @param authority the authority to set
	 */
	public void setAuthority(String authority) {
		this.authority = authority;
	}
	
	

	@jakarta.persistence.Transient transient LoginUserRoles old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(LoginUserRoles)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public LoginUserRoles gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
