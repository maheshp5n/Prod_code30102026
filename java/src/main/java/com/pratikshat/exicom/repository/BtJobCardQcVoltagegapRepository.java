package com.pratikshat.exicom.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.BtJobCardQcVoltagegap;

@Repository
public interface BtJobCardQcVoltagegapRepository extends JpaRepository<BtJobCardQcVoltagegap,Long>{
    
}
