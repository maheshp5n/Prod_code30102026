package com.pratikshat.exicom.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PostLoad;
import jakarta.persistence.Transient;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.pratikshat.exicom.interceptor.ObjectAuditListener;


@Entity
@EntityListeners({AuditingEntityListener.class,ObjectAuditListener.class})
public class BtProductReturnOrderItem extends Auditable<EmployeeDetails> implements OldPresist<BtProductReturnOrderItem>,Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String manualId;

    @ManyToOne(fetch = FetchType.LAZY)
    BtProducts products;

    Float quantityReturned;
    Float quantityReceived;

    Float customerQuantityReturned;
    Float customerQuantityReceived;

    @ManyToOne(fetch = FetchType.LAZY)
    EmployeeDetails owner;

    @ManyToOne(fetch = FetchType.LAZY)
    BtProductReturnOrder returnOrder;

    boolean synced=false;

    public BtProductReturnOrderItem(Long id) {
        this.id = id;
    }

    public BtProductReturnOrderItem() {
    }

    public BtProducts getProducts() {
        return products;
    }

    public void setProducts(BtProducts products) {
        this.products = products;
    }

    public Float getQuantityReturned() {
        return quantityReturned;
    }

    public void setQuantityReturned(Float quantityReturned) {
        this.quantityReturned = quantityReturned;
    }

    public Float getQuantityReceived() {
        return quantityReceived;
    }

    public void setQuantityReceived(Float quantityReceived) {
        this.quantityReceived = quantityReceived;
    }

    public BtProductReturnOrder getReturnOrder() {
        return returnOrder;
    }

    public void setReturnOrder(BtProductReturnOrder returnOrder) {
        this.returnOrder = returnOrder;
    }

    
    public Float getCustomerQuantityReturned() {
        return customerQuantityReturned;
    }

    public void setCustomerQuantityReturned(Float customerQuantityReturned) {
        this.customerQuantityReturned = customerQuantityReturned;
    }

    public Float getCustomerQuantityReceived() {
        return customerQuantityReceived;
    }

    public void setCustomerQuantityReceived(Float customerQuantityReceived) {
        this.customerQuantityReceived = customerQuantityReceived;
    }




    @Transient transient BtProductReturnOrderItem old;

    @Override
    @PostLoad
    public void old() {
        this.old=(BtProductReturnOrderItem)org.apache.commons.lang.SerializationUtils.clone(this);
    }

    @Override
    public BtProductReturnOrderItem gOld() {
        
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

    @Override
    public String toString() {
        return ""+this.id;
    }
    
    
}
