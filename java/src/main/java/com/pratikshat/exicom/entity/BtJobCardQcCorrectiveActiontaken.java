package com.pratikshat.exicom.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BtJobCardQcCorrectiveActiontaken {
    @Id
    Long id;
      
    String value;

    public BtJobCardQcCorrectiveActiontaken(Long id) {
        this.id = id;
    }
    public BtJobCardQcCorrectiveActiontaken() {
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
