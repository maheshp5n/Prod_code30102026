package com.pratikshat.exicom.repository;

import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.WccCustomerServiceAppointment;
import com.pratikshat.exicom.entity.WccCustomerServiceAppointmentId;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface WccCustomerServiceAppointmentRepository extends JpaRepository<WccCustomerServiceAppointment, WccCustomerServiceAppointmentId> {

	@Modifying
	@Query("DELETE FROM WccCustomerServiceAppointment wcSa WHERE wcSa.wccCustomer.id = :id")
	void deleteItemByWccId(@Param("id")Long id);

}
