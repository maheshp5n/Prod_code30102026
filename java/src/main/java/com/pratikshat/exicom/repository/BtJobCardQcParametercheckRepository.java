package com.pratikshat.exicom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.BtJobCardQcParametercheck;

@Repository
public interface BtJobCardQcParametercheckRepository extends JpaRepository<BtJobCardQcParametercheck,Long>{
    
}
