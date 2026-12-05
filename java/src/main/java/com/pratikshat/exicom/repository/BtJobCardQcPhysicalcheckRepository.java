package com.pratikshat.exicom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.BtJobCardQcPhysicalcheck;

@Repository
public interface BtJobCardQcPhysicalcheckRepository extends JpaRepository<BtJobCardQcPhysicalcheck,Long> {
    
}
