package com.pratikshat.exicom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratikshat.exicom.entity.BatteryFSRRecentVisit;

@Repository
public interface BatteryFSRRecentVisitRepository extends JpaRepository<BatteryFSRRecentVisit,Long> {

	BatteryFSRRecentVisit findByBatteryFSRIdAndVisitorId(long batteryFSRId,String username);
	
}
