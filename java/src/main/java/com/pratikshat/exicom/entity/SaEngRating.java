package com.pratikshat.exicom.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;

@Entity
public class SaEngRating {

	@Id
	@Column(name="sa_id")
	long id;
	
	@OneToOne(fetch = FetchType.LAZY)
	@MapsId
	@JoinColumn(name="sa_id")
	ServiceAppointment sa;
	@Column(length = 500)
	String userRemarks;
	
	int engrating;
	
	Date ratingDate;
	
	public SaEngRating() {}
	
	public SaEngRating(long id) {
		this.id=id;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public ServiceAppointment getSa() {
		return sa;
	}

	public void setSa(ServiceAppointment sa) {
		this.sa = sa;
	}

	public String getUserRemarks() {
		return userRemarks;
	}

	public void setUserRemarks(String userRemarks) {
		this.userRemarks = userRemarks;
	}


	public Date getRatingDate() {
		return ratingDate;
	}

	public void setRatingDate(Date ratingDate) {
		this.ratingDate = ratingDate;
	}

	public int getEngrating() {
		return engrating;
	}

	public void setEngrating(int engrating) {
		this.engrating = engrating;
	}
	
	
}
