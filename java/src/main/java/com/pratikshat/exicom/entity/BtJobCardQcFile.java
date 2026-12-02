package com.pratikshat.exicom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@EntityListeners({AuditingEntityListener.class})
public class BtJobCardQcFile extends Auditable<EmployeeDetails> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String fileType;
    String filePath;
    String fileName;

    @ManyToOne(fetch = FetchType.LAZY)
    BtJobCardQc jobCardQc;

    @ManyToOne(fetch = FetchType.LAZY)
    EmployeeDetails owner;

    public BtJobCardQcFile(){}
    public BtJobCardQcFile(Long id){
        this.id=id;
    }

    public String getFileType() {
        return fileType;
    }
    public void setFileType(String fileType) {
        this.fileType = fileType;
    }
    public String getFilePath() {
        return filePath;
    }
    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
    public String getFileName() {
        return fileName;
    }
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
    public BtJobCardQc getJobCardQc() {
        return jobCardQc;
    }
    public void setJobCardQc(BtJobCardQc jobCardQc) {
        this.jobCardQc = jobCardQc;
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
        
        return null;
    }

    @Override
    public void setManualId(String manualId) {
        
    }
    
}
