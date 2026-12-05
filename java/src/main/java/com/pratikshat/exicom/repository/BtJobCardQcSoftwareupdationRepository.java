package com.pratikshat.exicom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.BtJobCardQcSoftwareupdation;

@Repository
public interface BtJobCardQcSoftwareupdationRepository extends JpaRepository<BtJobCardQcSoftwareupdation,Long>{
    
}
