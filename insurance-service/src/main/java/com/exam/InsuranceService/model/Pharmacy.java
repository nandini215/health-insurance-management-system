package com.exam.InsuranceService.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="pharmacy")
public class Pharmacy {
	
	@Id
	private String technicianId;
	
	@Column(nullable = false,  length = 40)	
	private String pharmacyname;

	@Column(nullable = false,  length = 40)	
	private String techniciansname;

	@Column(nullable = false,  length = 10)	
	private String phonenumber;

	@Column(nullable = false,  length = 40)	
	private String email;

	@Column(nullable = false,  length = 255)	
	private String password;

	private String techgender;
	private String techaddress;
	private String techcity;
	
	@Column(nullable = false,  length = 6)	
	private String techpincode;
	
	public Pharmacy() { }
	
	public Pharmacy(String email, String password, String fullName) {
		this.email = email;
		this.password = password;
		this.techniciansname = fullName;
	}

	public String getTechnicianId() {
		return technicianId;
	}
	public void setTechnicianId(String technicianId) {
		this.technicianId = technicianId;
	}
	public String getPharmacyname() {
		return pharmacyname;
	}
	public void setPharmacyname(String pharmacyname) {
		this.pharmacyname = pharmacyname;
	}
	public String getTechniciansname() {
		return techniciansname;
	}
	public void setTechniciansname(String techniciansname) {
		this.techniciansname = techniciansname;
	}
	public String getPhonenumber() {
		return phonenumber;
	}
	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getTechgender() {
		return techgender;
	}
	public void setTechgender(String techgender) {
		this.techgender = techgender;
	}
	public String getTechaddress() {
		return techaddress;
	}
	public void setTechaddress(String techaddress) {
		this.techaddress = techaddress;
	}
	public String getTechcity() {
		return techcity;
	}
	public void setTechcity(String techcity) {
		this.techcity = techcity;
	}
	public String getTechpincode() {
		return techpincode;
	}
	public void setTechpincode(String techpincode) {
		this.techpincode = techpincode;
	}
	
	
}
