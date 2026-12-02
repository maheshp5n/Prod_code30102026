package com.pratikshat.exicom.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BtJobCardQcParametercheck {
    @Id
    Long id;
    
    String value;

    public BtJobCardQcParametercheck(Long id) {
        this.id = id;
    }
    public BtJobCardQcParametercheck() {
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
