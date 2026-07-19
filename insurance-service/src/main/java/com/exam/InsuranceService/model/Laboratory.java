package com.exam.InsuranceService.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="laboratory")
public class Laboratory {
	
	@Id
	private String luserId;
	
	@Column(nullable = false, length = 30)
	private String laboratoryname;
	
	@Column(nullable = false, length = 30)
	private String lusername;
	
	private String labservice;
	
	@Column(nullable = false, length = 10)
	private String lphone;
	
	@Column(nullable = false, unique = true, length = 40)	
	private String email;
		
	@Column(nullable = false, length = 255)
	private String password;
	
	private String lgender;
	private String laddress;
	private String lcity;
	
	@Column(nullable = false, length = 6)
	private String lpincode;
	
	
	public Laboratory(String luserId, String laboratoryname, String lusername, String labservice, String lphone,
			String email, String password, String lgender, String laddress, String lcity, String lpincode) {
		super();
		this.luserId = luserId;
		this.laboratoryname = laboratoryname;
		this.lusername = lusername;
		this.labservice = labservice;
		this.lphone = lphone;
		this.email = email;
		this.password = password;
		this.lgender = lgender;
		this.laddress = laddress;
		this.lcity = lcity;
		this.lpincode = lpincode;
	}

	
	public Laboratory() {
		
	}
	
	public String getLuserId() {
		return luserId;
	}

	public void setLuserId(String luserId) {
		this.luserId = luserId;
	}

	public String getLaboratoryname() {
		return laboratoryname;
	}

	public void setLaboratoryname(String laboratoryname) {
		this.laboratoryname = laboratoryname;
	}

	public String getLusername() {
		return lusername;
	}

	public void setLusername(String lusername) {
		this.lusername = lusername;
	}

	public String getLabservice() {
		return labservice;
	}

	public void setLabservice(String labservice) {
		this.labservice = labservice;
	}

	public String getLphone() {
		return lphone;
	}

	public void setLphone(String lphone) {
		this.lphone = lphone;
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

	public String getLgender() {
		return lgender;
	}

	public void setLgender(String lgender) {
		this.lgender = lgender;
	}

	public String getLaddress() {
		return laddress;
	}

	public void setLaddress(String laddress) {
		this.laddress = laddress;
	}

	public String getLcity() {
		return lcity;
	}

	public void setLcity(String lcity) {
		this.lcity = lcity;
	}

	public String getLpincode() {
		return lpincode;
	}

	public void setLpincode(String lpincode) {
		this.lpincode = lpincode;
	}

	
	
	


}
