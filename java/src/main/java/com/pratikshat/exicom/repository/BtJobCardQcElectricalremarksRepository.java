package com.pratikshat.exicom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.BtJobCardQcElectricalremarks;

@Repository
public interface BtJobCardQcElectricalremarksRepository extends JpaRepository<BtJobCardQcElectricalremarks,Long>{
    
}
