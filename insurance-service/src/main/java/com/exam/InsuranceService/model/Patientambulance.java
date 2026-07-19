package com.exam.InsuranceService.model;


import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="patientamblc")
public class Patientambulance {
	
	@Id @GeneratedValue
	private long Id;
	


	@Column(nullable = false, length = 10)
	private String patientname;
	
	@Column(nullable = false)
	private String patientid;
	
	@Column(nullable = false)
	private String driverid;
	
	private String nofservice;
	private Date date;
	private String finalamount;
	
	
	public Patientambulance() {
		
	}
	
	public long getId() {
		return Id;
	}

	public void setId(long id) {
		Id = id;
	}
	

	public String getPatientname() {
		return patientname;
	}

	public void setPatientname(String patientname) {
		this.patientname = patientname;
	}

	public String getPatientid() {
		return patientid;
	}

	public void setPatientid(String patientid) {
		this.patientid = patientid;
	}

	public String getDriverid() {
		return driverid;
	}

	public void setDriverid(String driverid) {
		this.driverid = driverid;
	}

	public String getNofservice() {
		return nofservice;
	}

	public void setNofservice(String nofservice) {
		this.nofservice = nofservice;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getFinalamount() {
		return finalamount;
	}

	public void setFinalamount(String finalamount) {
		this.finalamount = finalamount;
	}

	
	
	
}
