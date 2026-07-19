package com.exam.InsuranceService.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="patientlab")
public class Patientlab {
	
	
	@Id @GeneratedValue
	private long Id;
	
	
	@Column(nullable = false, length = 20)	
	private String patientname;
	
	@Column(nullable = false)	
	private String patientid;

	@Column(nullable = false)	
	private String labguideid;

	@Column(nullable = false, length = 40)	
	private String testnme;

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
	public String getLabguideid() {
		return labguideid;
	}
	public void setLabguideid(String labguideid) {
		this.labguideid = labguideid;
	}
	public String getTestnme() {
		return testnme;
	}
	public void setTestnme(String testnme) {
		this.testnme = testnme;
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
