package com.pratikshat.exicom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.BtServiceOrderItemReturnReceive;
import com.pratikshat.exicom.repository.custom.BtServiceOrderItemReturnReceiveCustom;

@Repository
public interface BtServiceOrderItemReturnReceiveRepository extends JpaRepository<BtServiceOrderItemReturnReceive,Long>,BtServiceOrderItemReturnReceiveCustom {
    
}
