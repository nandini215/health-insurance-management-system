package com.example.insurance.model;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name="mydata")
public class MyData {
	@Id
	@GeneratedValue
	private long id;
	private int status;
    private String patId;

    public MyData(long id, int status, String patId) {
		super();
		this.id = id;
		this.status = status;
		this.patId = patId;
	}
	
   
    
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getPatId() {
		return patId;
	}
	public void setPatId(String patId) {
		this.patId = patId;
	}
}
