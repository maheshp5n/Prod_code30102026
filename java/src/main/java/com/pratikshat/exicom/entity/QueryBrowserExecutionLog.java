package com.pratikshat.exicom.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;



@Entity
public class QueryBrowserExecutionLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    EmployeeDetails executionBy;
    Date executionDate;

    @Column(columnDefinition = "TEXT")
    String query;

    

    public QueryBrowserExecutionLog() {
    }

    public QueryBrowserExecutionLog(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EmployeeDetails getExecutionBy() {
        return executionBy;
    }

    public void setExecutionBy(EmployeeDetails executionBy) {
        this.executionBy = executionBy;
    }

    public Date getExecutionDate() {
        return executionDate;
    }

    public void setExecutionDate(Date executionDate) {
        this.executionDate = executionDate;
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    
}
