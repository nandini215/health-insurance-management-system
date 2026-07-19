package com.exam.InsuranceService.model;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="checkup")
public class Patientcheckup {
	
	@Id
	@GeneratedValue

	private long id;
	@Column(nullable = false, length = 30)
	private String patientname;
	
	@Column(nullable = false)
	private String patientid;	
	
	private int age;
	private String sex;
	private String cp;
	private int trestbps;
	private int chol;
	private String fbs;
	private String restecg;
	private int thalach;
	private String exang;
	private String oldpeak;
	private String slope;
	private int ca;
	private String thal;
	private String textarea;
	
	
	
	
	public long getId() {
		return id;
	}
	public void setId(long id1) {
		id = id1;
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
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getSex() {
		return sex;
	}
	public void setSex(String sex) {
		this.sex = sex;
	}
	public String getCp() {
		return cp;
	}
	public void setCp(String cp) {
		this.cp = cp;
	}
	public int getTrestbps() {
		return trestbps;
	}
	public void setTrestbps(int trestbps) {
		this.trestbps = trestbps;
	}
	public int getChol() {
		return chol;
	}
	public void setChol(int chol) {
		this.chol = chol;
	}
	public String getFbs() {
		return fbs;
	}
	public void setFbs(String fbs) {
		this.fbs = fbs;
	}
	public String getRestecg() {
		return restecg;
	}
	public void setRestecg(String restecg) {
		this.restecg = restecg;
	}
	public int getThalach() {
		return thalach;
	}
	public void setThalach(int thalach) {
		this.thalach = thalach;
	}
	public String getExang() {
		return exang;
	}
	public void setExang(String exang) {
		this.exang = exang;
	}
	public String getOldpeak() {
		return oldpeak;
	}
	public void setOldpeak(String oldpeak) {
		this.oldpeak = oldpeak;
	}
	public String getSlope() {
		return slope;
	}
	public void setSlope(String slope) {
		this.slope = slope;
	}
	public int getCa() {
		return ca;
	}
	public void setCa(int ca) {
		this.ca = ca;
	}
	public String getThal() {
		return thal;
	}
	public void setThal(String thal) {
		this.thal = thal;
	}
	public String getTextarea() {
		return textarea;
	}
	public void setTextarea(String textarea) {
		this.textarea = textarea;
	}
	
	
	
		
	
	
}
