package com.pratikshat.exicom.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BtJobCardQcVoltagegap {
    @Id
    Long id;
    
    String value;

    public BtJobCardQcVoltagegap(Long id) {
        this.id = id;
    }
    public BtJobCardQcVoltagegap() {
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
