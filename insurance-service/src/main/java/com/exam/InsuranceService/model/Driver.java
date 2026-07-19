package com.exam.InsuranceService.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="driver")
public class Driver {
	
	@Id
	private String driverId;
	
	@Column(nullable = false,  length = 20)	
	private String drivername;
	
	@Column(nullable = false,  length = 10)	
	private String drivernumber;
	
	@Column(nullable = false, unique = true, length = 40)	
	private String driveremail;

	@Column(nullable = false,  length = 10)	
	private String driverpassword;

	private String drivergender;
	private String driveraddress;
	private String drivercity;
	
	@Column(nullable = false, unique = true, length = 40)	
	private String driverpincode;

	
	
	public String getDriverId() {
		return driverId;
	}
	public void setDriverId(String driverId) {
		this.driverId = driverId;
	}
	public String getDrivername() {
		return drivername;
	}
	public void setDrivername(String drivername) {
		this.drivername = drivername;
	}
	public String getDrivernumber() {
		return drivernumber;
	}
	public void setDrivernumber(String drivernumber) {
		this.drivernumber = drivernumber;
	}
	public String getDriveremail() {
		return driveremail;
	}
	public void setDriveremail(String driveremail) {
		this.driveremail = driveremail;
	}
	public String getDriverpassword() {
		return driverpassword;
	}
	public void setDriverpassword(String driverpassword) {
		this.driverpassword = driverpassword;
	}
	public String getDrivergender() {
		return drivergender;
	}
	public void setDrivergender(String drivergender) {
		this.drivergender = drivergender;
	}
	public String getDriveraddress() {
		return driveraddress;
	}
	public void setDriveraddress(String driveraddress) {
		this.driveraddress = driveraddress;
	}
	public String getDrivercity() {
		return drivercity;
	}
	public void setDrivercity(String drivercity) {
		this.drivercity = drivercity;
	}
	public String getDriverpincode() {
		return driverpincode;
	}
	public void setDriverpincode(String driverpincode) {
		this.driverpincode = driverpincode;
	}


}
