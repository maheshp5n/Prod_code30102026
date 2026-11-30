package com.pratikshat.exicom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.AnnexureRecentVisit;

@Repository
public interface AnnexureRecentVisitRepository extends JpaRepository<AnnexureRecentVisit,Long> {

	AnnexureRecentVisit findByAnnexureIdAndVisitorEmailId(long annexureId,String username);
}
