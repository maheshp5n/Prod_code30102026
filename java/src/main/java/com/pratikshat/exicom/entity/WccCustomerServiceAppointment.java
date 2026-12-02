package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class WccCustomerServiceAppointment extends Auditable<EmployeeDetails> implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EmbeddedId
    private WccCustomerServiceAppointmentId embeddedId;
	
	
	@ManyToOne(fetch = FetchType.LAZY)
	@MapsId("wccCustomerId")
	WccCustomer wccCustomer;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@MapsId("serviceAppointmentId")
	ServiceAppointment serviceAppointment;
	
	
	@Override
	public void setId(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public EmployeeDetails getOwner() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setOwner(EmployeeDetails u) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getManualId() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setManualId(String manualId) {
		// TODO Auto-generated method stub
		
	}
	
	public WccCustomerServiceAppointmentId getEmbeddedId() {
        return embeddedId;
    }

    public void setEmbeddedId(WccCustomerServiceAppointmentId embeddedId) {
        this.embeddedId = embeddedId;
    }

	public WccCustomer getWccCustomer() {
		return wccCustomer;
	}

	public void setWccCustomer(WccCustomer wccCustomer) {
		this.wccCustomer = wccCustomer;
	}

	public ServiceAppointment getServiceAppointment() {
		return serviceAppointment;
	}

	public void setServiceAppointment(ServiceAppointment serviceAppointment) {
		this.serviceAppointment = serviceAppointment;
	}
}
