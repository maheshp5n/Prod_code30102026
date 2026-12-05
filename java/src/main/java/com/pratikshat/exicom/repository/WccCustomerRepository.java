package com.pratikshat.exicom.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.CustomerPo;
import com.pratikshat.exicom.entity.WccCustomer;
import com.pratikshat.exicom.model.response.ServiceAppointmentResponse;
import com.pratikshat.exicom.model.response.WccCustomerFlatDTO;

@Repository
public interface WccCustomerRepository extends JpaRepository<WccCustomer, Long> {

	@Query("SELECT new com.pratikshat.exicom.model.response.ServiceAppointmentResponse(sa) "+ 
	        "FROM ServiceAppointment sa "+
			"JOIN sa.caseDetails cd "+
			"JOIN cd.caseReason cr "+
			"JOIN cd.status cst "+
			"JOIN cd.site st "+
			"JOIN st.account act "+
			"JOIN st.circle crl "+
	        "LEFT JOIN WccCustomerServiceAppointment wcsa ON wcsa.serviceAppointment = sa "+
	        "WHERE cd.PONumber=:PONumber "+
	        "AND cr.caseReasonDetailsName=:activity "+
	        "AND act.name=:customerName "+
	        "AND crl.circleName=:circleName "+
	        "AND cst.id=2 "+
	        "AND wcsa.serviceAppointment IS NULL ")
	List<ServiceAppointmentResponse> getServiceAppointmentForCreatingWcc(@Param("PONumber")String PONumber, 
			@Param("activity")String activity, @Param("customerName")String customerName, 
			@Param("circleName")String circleName);
	
	
	@Query("SELECT c FROM WccCustomer c " +
	           "LEFT JOIN c.account a " +
	           "LEFT JOIN c.circle ci " +
	           "LEFT JOIN c.status st " +
	           "LEFT JOIN c.owner onr "+
	           "LEFT JOIN c.createdBy cby "+
	           "LEFT JOIN c.lastModifiedBy mby "+
	           "WHERE (:poNumber IS NULL OR c.poNumber LIKE %:poNumber%) " +
	           "AND (:accountName IS NULL OR a.name LIKE %:accountName%) " +
	           "AND (:circleName IS NULL OR ci.circleName LIKE %:circleName%) "+
			   "AND (:activity IS NULL OR c.activity LIKE %:activity%)")
	    Page<WccCustomer> searchWccCustomer(
	            @Param("poNumber") String poNumber,
	            @Param("accountName") String accountName,
	            @Param("circleName") String circleName,
	            @Param("activity") String activity,
	            Pageable pageable);
	
	
	@Query("SELECT c FROM WccCustomer c " +
	           "LEFT JOIN c.account a " +
	           "LEFT JOIN c.circle ci " +
	           "LEFT JOIN c.owner onr " +
	           "LEFT JOIN c.status st " +
	           "LEFT JOIN c.createdBy cby "+
	           "LEFT JOIN c.lastModifiedBy mby "+
	           "WHERE (:poNumber IS NULL OR c.poNumber LIKE %:poNumber%) " +
	           "AND (:accountName IS NULL OR a.name LIKE %:accountName%) " +
	           "AND (:circleName IS NULL OR ci.circleName LIKE %:circleName%) "+
			   "AND (:activity IS NULL OR c.activity LIKE %:activity%) "+
			   "AND onr.emailId=:owner")
	    Page<WccCustomer> searchWccCustomerWithOwner(
	            @Param("poNumber") String poNumber,
	            @Param("accountName") String accountName,
	            @Param("circleName") String circleName,
	            @Param("activity") String activity,
	            @Param("owner") String owner,
	            Pageable pageable);
	
	
	@Query("SELECT new com.pratikshat.exicom.model.response.ServiceAppointmentResponse(sa) "+ 
	        "FROM ServiceAppointment sa "+
			"JOIN sa.caseDetails cd "+
			"JOIN cd.caseReason cr "+
			"JOIN cd.status cst "+
			"JOIN cd.site st "+
			"JOIN st.account act "+
			"JOIN st.circle crl "+
	        "JOIN WccCustomerServiceAppointment wcsa ON wcsa.serviceAppointment = sa "+
			"JOIN wcsa.wccCustomer wcc "+
	        "WHERE wcc.id=:id")
	List<ServiceAppointmentResponse> getServiceAppointmentForWcc(@Param("id")Long id);
	

	@Query("SELECT COALESCE(MAX(c.seqNo), 0) + 1 FROM WccCustomer c")
	long getNextSeq();


	@Query(value ="Select " +
			"wc.manual_id as manualId, " +
			"wc.id as Id, " +
			"cp.total_quantity as totalQuantity, " +
			"cp.consumed_quantity as usedQuantity, " +
			"cp.consumed_amount as usedAmount, " +
			"cp.remaining_amount as remainingAmount, " + 
			"sa.appointment_number as appointmentNumber, " +
			"cd.close_date as closeDate, " +
			"cd.manual_id as caseNumber, " +
			"acc.name as customerName, " +
			"ct.case_types_name as caseType, " +
			"crd.case_reason_details_name as caseReason, " +
			"cp.circle_circle_name as circleName, " +
			"cp.po_number as poNumber, " +
			"sa.service_appointment_id as saId, " +
			"wcs.name as status " +
			"FROM wcc_customer wc " +
			"LEFT JOIN customer_po cp on wc.po_number=cp.po_number " +
			"LEFT JOIN wcc_customer_service_appointment wcsa on wcsa.wcc_customer_id=wc.id " +
			"LEFT JOIN service_appointment sa on sa.service_appointment_id=wcsa.service_appointment_service_appointment_id " +
			"LEFT JOIN case_details cd on cd.case_id = sa.case_details_case_id " +
			"LEFT JOIN accounts acc on acc.sap_customer_number= cp.account_sap_customer_number " +
			"LEFT JOIN case_types ct on cd.case_type_case_type_id=ct.case_type_id " +
			"LEFT JOIN case_reason_details crd on cd.case_reason_reason_id =crd.reason_id " +
			"LEFT JOIN wcc_customer_status wcs on wcs.id=wc.status_id " +
			"WHERE wc.id =:wccCustomerId ",
			nativeQuery = true )
	List<Map<String, Object>> getData(@Param("wccCustomerId")Long wccCutomerID);
	
}
