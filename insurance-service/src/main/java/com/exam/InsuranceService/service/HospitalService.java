package com.exam.InsuranceService.service;

import org.springframework.http.ResponseEntity;

import com.exam.InsuranceService.model.Admin;
import com.exam.InsuranceService.model.Appointment;
import com.exam.InsuranceService.model.Doctor;
import com.exam.InsuranceService.model.Driver;
import com.exam.InsuranceService.model.Laboratory;
import com.exam.InsuranceService.model.Patientambulance;
import com.exam.InsuranceService.model.Patientcheckup;
import com.exam.InsuranceService.model.Patientform;
import com.exam.InsuranceService.model.Patientlab;
import com.exam.InsuranceService.model.Patientpharmeasy;
import com.exam.InsuranceService.model.Pharmacy;



public interface HospitalService {
	
	public ResponseEntity<String> patientRegistration(Patientform data);
	public ResponseEntity<String> doctorRegistration(Doctor data);
	public ResponseEntity<String> laboratoryRegistration(Laboratory data);	
	public ResponseEntity<String> driverRegistration(Driver data);	
	public ResponseEntity<String> pharmeasyRegistration(Pharmacy data);	
	public ResponseEntity<String> addpatientlab(Patientlab data);	
	public ResponseEntity<String> addpatientAmblc(Patientambulance data);	
	public ResponseEntity<String> addpatientchek(Patientcheckup data);	
	public ResponseEntity<String> addpatientpharm(Patientpharmeasy data);	
	public ResponseEntity<String> adminregister(Admin data);	
	public ResponseEntity<String> Apointmentregister(Appointment data);	


}
