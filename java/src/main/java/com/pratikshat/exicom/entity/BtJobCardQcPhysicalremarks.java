package com.pratikshat.exicom.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BtJobCardQcPhysicalremarks {
    @Id
    Long id;
   
    String value;

    public BtJobCardQcPhysicalremarks(Long id) {
        this.id = id;
    }
    public BtJobCardQcPhysicalremarks() {
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getValue() {
        return value;
    }
    public void setValue(String value) {
        this.value = value;
    }

    
}
