package com.pratikshat.exicom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.BtCustomerInventoryOut;
import com.pratikshat.exicom.repository.custom.BtCustomerInventoryOutRepositoryCustom;

@Repository
public interface BtCustomerInventoryOutRepository extends JpaRepository<BtCustomerInventoryOut,Long>,BtCustomerInventoryOutRepositoryCustom {
    
}
