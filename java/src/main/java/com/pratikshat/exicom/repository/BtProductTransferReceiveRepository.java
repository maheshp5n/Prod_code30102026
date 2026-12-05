package com.pratikshat.exicom.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pratikshat.exicom.entity.BtProductTransferReceive;
import com.pratikshat.exicom.repository.custom.BtProductTransferReceiveRepositoryCustom;

public interface BtProductTransferReceiveRepository extends JpaRepository<BtProductTransferReceive,Long>,BtProductTransferReceiveRepositoryCustom{
    
}
