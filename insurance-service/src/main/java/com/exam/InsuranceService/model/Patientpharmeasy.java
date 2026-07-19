package com.exam.InsuranceService.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name="patientpharm")
public class Patientpharmeasy {
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long Id;

	
	@Column(nullable = false, length = 30)
	private String patientname;

	@Column(nullable = false, length = 30)
	private String patientid;

	@Column(nullable = false, length = 30)
	private String technicianid;

	
	@Column(nullable = false, length = 50)
	private String medicine;

	private Date date;
	private String finalamount;
	
	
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
	
	public String getMedicine() {
		return medicine;
	}
	public void setMedicine(String medicine) {
		this.medicine = medicine;
	}
	public String getTechnicianid() {
		return technicianid;
	}
	public void setTechnicianid(String technicianid) {
		this.technicianid = technicianid;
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
