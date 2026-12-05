package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PostLoad;
import jakarta.persistence.Transient;

import org.apache.commons.lang.SerializationUtils;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.pratikshat.exicom.interceptor.ObjectAuditListener;

@Entity
@EntityListeners({AuditingEntityListener.class,ObjectAuditListener.class})
public class BtServiceOrderItemReceive extends Auditable<EmployeeDetails> implements Serializable,OldPresist<BtServiceOrderItemReceive>{
    
    //ID WILL BE SAME OF SERVICE ORDER ITEM MAKING ONE TO ONE RELATION WITHOUT PROPER ANNOTATION
    
    @Id
    Long id;

    String manualId;

    @ManyToOne(fetch = FetchType.LAZY)
    EmployeeDetails owner;

    @ManyToOne(fetch = FetchType.LAZY)
    BtServiceOrderItem serviceOrderItem;

    public BtServiceOrderItemReceive(Long id){
        this.id=id;
    }
    public BtServiceOrderItemReceive(){

    }

    @Transient transient BtServiceOrderItemReceive old;

    @Override
    @PostLoad
    public void old() {
        
        this.old=(BtServiceOrderItemReceive)SerializationUtils.clone(this);
    }

    @Override
    public BtServiceOrderItemReceive gOld() {
        
        return this.old;
    }

    @Override
    public Long getId() {
        
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id=id;
        
    }

    @Override
    public EmployeeDetails getOwner() {
        return this.owner;
    }

    @Override
    public void setOwner(EmployeeDetails u) {
        this.owner=u;
        
    }

    @Override
    public String getManualId() {
        return this.manualId;
    }

    @Override
    public void setManualId(String manualId) {
       this.manualId=manualId;
        
    }
    public BtServiceOrderItem getServiceOrderItem() {
        return serviceOrderItem;
    }
    public void setServiceOrderItem(BtServiceOrderItem serviceOrderItem) {
        this.serviceOrderItem = serviceOrderItem;
    }
    
    
    
}
