package com.exam.InsuranceService.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="discharge")
public class Discharge {
	@Id
	@GeneratedValue
	private Long id;
	

}
