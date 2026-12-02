package com.pratikshat.exicom.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
public class WccCustomerServiceAppointmentId implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private Long wccCustomerId;
    private Long serviceAppointmentId;

    // Getters and setters
    public Long getWccCustomerId() {
        return wccCustomerId;
    }

    public void setWccCustomerId(Long wccCustomerId) {
        this.wccCustomerId = wccCustomerId;
    }

    public Long getServiceAppointmentId() {
        return serviceAppointmentId;
    }

    public void setServiceAppointmentId(Long serviceAppointmentId) {
        this.serviceAppointmentId = serviceAppointmentId;
    }

    // Equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WccCustomerServiceAppointmentId that = (WccCustomerServiceAppointmentId) o;
        return Objects.equals(wccCustomerId, that.wccCustomerId) &&
               Objects.equals(serviceAppointmentId, that.serviceAppointmentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(wccCustomerId, serviceAppointmentId);
    }
}
