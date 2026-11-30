package com.pratikshat.exicom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.CustomerPo;

import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface CustomerPoRepository extends JpaRepository<CustomerPo, Long>{

	@Query("SELECT c FROM CustomerPo c " +
	           "LEFT JOIN c.account a " +
	           "LEFT JOIN c.circle ci " +
	           "WHERE (:poNumber IS NULL OR c.poNumber LIKE %:poNumber%) " +
	           "AND (:accountName IS NULL OR a.name LIKE %:accountName%) " +
	           "AND (:circleName IS NULL OR ci.circleName LIKE %:circleName%) "+
			   "AND (:activity IS NULL OR c.activity LIKE %:activity%)")
	    Page<CustomerPo> searchCustomerPo(
	            @Param("poNumber") String poNumber,
	            @Param("accountName") String accountName,
	            @Param("circleName") String circleName,
	            @Param("activity") String activity,
	            Pageable pageable);
	
	
	@Query("SELECT c FROM CustomerPo c " +
	           "LEFT JOIN c.account a " +
	           "LEFT JOIN c.circle ci " +
	           "LEFT JOIN c.owner onr " +
	           "WHERE (:poNumber IS NULL OR c.poNumber LIKE %:poNumber%) " +
	           "AND (:accountName IS NULL OR a.name LIKE %:accountName%) " +
	           "AND (:circleName IS NULL OR ci.circleName LIKE %:circleName%) "+
			   "AND (:activity IS NULL OR c.activity LIKE %:activity%) "+
			   "AND onr.emailId=:owner")
	    Page<CustomerPo> searchCustomerPoWithOwner(
	            @Param("poNumber") String poNumber,
	            @Param("accountName") String accountName,
	            @Param("circleName") String circleName,
	            @Param("activity") String activity,
	            @Param("owner") String owner,
	            Pageable pageable);
	
	
	
	@Query("SELECT c.poNumber as poNumber, "+
				"c.activity as activity, "+
				"a.name as customerName, "+
				"ci.circleName as circleName, "+
				"c.poDate as poDate, "+
				"c.poValidityDate as poValidityDate "+
				"FROM CustomerPo c " +
				"LEFT JOIN c.account a " +
				"LEFT JOIN c.circle ci " +
				"WHERE c.poNumber LIKE :poNumber% " +
				"AND a.name=:accountName " +
				"AND ci.circleName=:circleName "+
			   	"AND c.activity=:activity "+ 
				"AND c.poValidityDate >=CURRENT_DATE")
	Page<Map<String,String>> searchCustomerPoForCase(
	            @Param("poNumber") String poNumber,
	            @Param("accountName") String accountName,
	            @Param("circleName") String circleName,
	            @Param("activity") String activity, Pageable pageable);
	
	
	@Query("SELECT c FROM CustomerPo c " +
	           "LEFT JOIN c.account a " +
	           "LEFT JOIN c.circle ci " +
	           "WHERE c.poNumber=:poNumber " +
	           "AND a.name=:accountName " +
	           "AND ci.circleName=:circleName "+
			   "AND c.activity=:activity "+
			   "AND c.poValidityDate >=CURRENT_DATE")
	CustomerPo getCustomerPoByPoNumberAndAccountAndCircleAndActivity(
            @Param("poNumber") String poNumber,
            @Param("accountName") String accountName,
            @Param("circleName") String circleName,
            @Param("activity") String activity);
	
	
	Optional<CustomerPo> findByPoNumber(String poNumber);
	
	@Query("SELECT c FROM CustomerPo c " + 
				"LEFT JOIN c.account a " + 
				"LEFT JOIN c.circle ci " +
			"WHERE c.poNumber=:poNumber " + 
			  "AND (:accountName IS NULL OR a.name LIKE %:accountName%) "+
			 "AND (:circleName IS NULL OR ci.circleName LIKE %:circleName%) "+
			 "AND (:activity IS NULL OR c.activity LIKE %:activity%)")
	Optional<CustomerPo> findCustomerPo(@Param("poNumber") String poNumber, @Param("accountName") String accountName,
			@Param("circleName") String circleName, @Param("activity") String activity);
	
}
