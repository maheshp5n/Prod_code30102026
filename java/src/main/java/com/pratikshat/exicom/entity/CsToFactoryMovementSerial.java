package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class CsToFactoryMovementSerial {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	String serialNumber;
	@ManyToOne(fetch=FetchType.LAZY)
	CsToFactoryMovement csToFactoryMovement;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSerialNumber() {
		return serialNumber;
	}
	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}
	public CsToFactoryMovement getCsToFactoryMovement() {
		return csToFactoryMovement;
	}
	public void setCsToFactoryMovement(CsToFactoryMovement csToFactoryMovement) {
		this.csToFactoryMovement = csToFactoryMovement;
	}
	
	
	
}
