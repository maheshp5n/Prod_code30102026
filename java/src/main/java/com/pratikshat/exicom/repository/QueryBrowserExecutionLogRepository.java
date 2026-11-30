package com.pratikshat.exicom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.QueryBrowserExecutionLog;

@Repository
public interface QueryBrowserExecutionLogRepository extends JpaRepository<QueryBrowserExecutionLog,Long> {
    
}
