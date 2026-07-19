package com.exam.InsuranceService.controller;



import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.exam.InsuranceService.model.Admin;
import com.exam.InsuranceService.model.Appointment;
import com.exam.InsuranceService.model.Doctor;
import com.exam.InsuranceService.model.Driver;
import com.exam.InsuranceService.model.Laboratory;
import com.exam.InsuranceService.model.Patientform;
import com.exam.InsuranceService.model.Patientlab;
import com.exam.InsuranceService.model.Patientpharmeasy;
import com.exam.InsuranceService.model.Pharmacy;
import com.exam.InsuranceService.service.HospitalServiceImp;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
@RestController
@CrossOrigin(origins =  "*")
public class HospitalController {
	
	
	@Autowired
	private HospitalServiceImp hospitalServiceImp;
	
	
	
	 @PostMapping("/patientform") 
	 public ResponseEntity<String> register(@RequestBody Patientform data) throws JsonProcessingException {
		 System.out.println("Hello controller");
		 System.out.println(data.getPatientId()+" "+data.getInsuranceId()+" "+data.getPatientWeight());
		 
		  ResponseEntity<String> result= hospitalServiceImp.patientRegistration(data);  
			 ObjectMapper objectMapper = new ObjectMapper();
			 String jsonResult = objectMapper.writeValueAsString(result);
			 // Print the JSON string
			 System.out.println(jsonResult);
			 return result;
			 }


	 @PostMapping("/laboratorysignup") 
	 public ResponseEntity<String> laboratoryregister(@RequestBody Laboratory data) throws JsonProcessingException {
		 System.out.println("LAB REGISTRATION");
		 System.out.println(data.getLuserId());
		 ResponseEntity<String> result= hospitalServiceImp.laboratoryRegistration(data); 
		 ObjectMapper objectMapper = new ObjectMapper();
		 String jsonResult = objectMapper.writeValueAsString(result);
		 // Print the JSON string
		 System.out.println(jsonResult);
		 return result;
		 }

	 @PostMapping("/driversignup") 
	 public ResponseEntity<String> driverregister(@RequestBody Driver data) throws JsonProcessingException {
		 System.out.println(data.getDriverId());		 
		 ResponseEntity<String> result= hospitalServiceImp.driverRegistration(data);  
		 ObjectMapper objectMapper = new ObjectMapper();
		 String jsonResult = objectMapper.writeValueAsString(result);
		 // Print the JSON string
		 System.out.println(jsonResult);
		 return result;
		 }
	 
	 @PostMapping(value="/pharmeasysignup")
	 public ResponseEntity<String> pharmeasyregister(@RequestBody Pharmacy data) throws JsonProcessingException {
		 System.out.println(data.getTechnicianId());
		 ResponseEntity<String> result= hospitalServiceImp.pharmeasyRegistration(data);
//		 System.out.println(result);
		// Convert the ResponseEntity<String> to a JSON string
		 ObjectMapper objectMapper = new ObjectMapper();
		 String jsonResult = objectMapper.writeValueAsString(result);
		 // Print the JSON string
		 System.out.println(jsonResult);
		 return result;
		 }
	 
	 @PostMapping(value = "/doctorsignup")
		//public String register(HttpServletRequest request, Doctor doctor, Model model) {
		 public ResponseEntity<String> doctorregister(@RequestBody Doctor doctor) throws JsonProcessingException {
			ResponseEntity<String> result= hospitalServiceImp.doctorRegistration(doctor);
			 System.out.println("User Email" + doctor.getemail());
			 ObjectMapper objectMapper = new ObjectMapper();
			 String jsonResult = objectMapper.writeValueAsString(result);
			 // Print the JSON string
			 System.out.println(jsonResult);
			 return result;
		}
	 
	 @PostMapping("/adminsignup") 
	 public ResponseEntity<String> adminregister(@RequestBody Admin data) throws JsonProcessingException {
		 System.out.println(data.getEmail());
		 ResponseEntity<String> result= hospitalServiceImp.adminRegistration(data); 
		 
		 ObjectMapper objectMapper = new ObjectMapper();
		 String jsonResult = objectMapper.writeValueAsString(result);
		 // Print the JSON string
		 System.out.println(jsonResult);
		 return result;
		 }
	 
	 @PostMapping("/addlabpatient") 
	 public ResponseEntity<String> addpatientlab(@RequestBody Patientlab data) {
		 return hospitalServiceImp.patientLab(data); 
		 }
	 

	 @PostMapping("/patientpharmeasy") 
	 public ResponseEntity<String> addpatientpharm(@RequestBody Patientpharmeasy data) {
		 return hospitalServiceImp.patientaddpharm(data); 
		 }
	 @PostMapping("/apointment") 
	 public ResponseEntity<String> patientApointment(@RequestBody Appointment data) {
		 return hospitalServiceImp.patientappointment(data); 
		 }

}
