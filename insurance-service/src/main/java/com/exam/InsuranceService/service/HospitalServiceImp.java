package com.exam.InsuranceService.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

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
import com.exam.InsuranceService.model.PdfUpload;
import com.exam.InsuranceService.model.Pharmacy;
import com.exam.InsuranceService.repository.Adminrepo;
import com.exam.InsuranceService.repository.Appointmentrepo;
import com.exam.InsuranceService.repository.Doctorrepo;
import com.exam.InsuranceService.repository.Driverrepo;
import com.exam.InsuranceService.repository.FileRepo;
import com.exam.InsuranceService.repository.Laboratoryrepo;
import com.exam.InsuranceService.repository.Patientamblcrepo;
import com.exam.InsuranceService.repository.Patientcheckrepo;
import com.exam.InsuranceService.repository.Patientlabrepo;
import com.exam.InsuranceService.repository.Patientpharmrepo;
import com.exam.InsuranceService.repository.Patientrepo;
import com.exam.InsuranceService.repository.Pharmacyrepo;
import com.exam.InsuranceService.utility.SecurityUtility;
@Service
public class HospitalServiceImp  {
	
	
	@Autowired
	private Patientrepo patientrepo;
	
	@Autowired
	private Doctorrepo doctorrepo;
	
	@Autowired
	private Laboratoryrepo laboratoryrepo;
	
	@Autowired
	private Driverrepo driverrepo;
	
	@Autowired
	private Pharmacyrepo pharmeasyrepo;
	
	@Autowired
	private Patientlabrepo patientlabrepo;
	
	@Autowired
	private Patientamblcrepo patientamblcrepo;
	
	@Autowired
	private Patientcheckrepo patientcheckrepo;
	
	@Autowired
	private Patientpharmrepo patientpharmrepo;
	
	@Autowired
	private Adminrepo adminrepo;
	
	@Autowired
	private Appointmentrepo appointmentrepo;
	
	@Autowired
	private FileRepo fileRepo;
	
	String id="";
	 
 //register code
	
	public ResponseEntity<String> patientRegistration(Patientform data) {
		
		// TODO Auto-generated method stub
		boolean isAlreadyExited = patientrepo.existsBypatientId(data.getPatientId());
		if(isAlreadyExited){
			 return ResponseEntity.ok("patient Id Is Already Exited");
		}
		
		patientrepo.save(data);
		return ResponseEntity.ok("Patient Successfully registered");
		
	}
	
	
    public ResponseEntity<String> doctorRegistration(Doctor data) {
		
		// TODO Auto-generated method stub
		boolean isAlreadyExited = doctorrepo.existsBydoctorId(data.getDoctorId());
		if(isAlreadyExited){
			 return ResponseEntity.ok("Doctor Id Is Already Exited");
		}
		
	//	data.setPassword(SecurityUtility.passwordEncoder5().encode(data.getPassword()));
		//data.setpassword(SecurityUtility.passwordEncoder3().encode("john2020"));
		//System.out.println(data.getPassword());
		//doctorrepo.save(data);
	//	return ResponseEntity.ok("Doctor Successfully registered");
		try {
		data.setPassword(SecurityUtility.passwordEncoder5().encode(data.getPassword()));
		System.out.println(data.getPassword());
		Doctor doc= doctorrepo.save(data);
		if (doc != null) {
		    // Data has been saved
			return ResponseEntity.ok("true");
		} }
		catch(DataAccessException e)
		{
		    // Data saving failed
			 e.printStackTrace();
			return ResponseEntity.ok("false");
		}
		return ResponseEntity.ok("Unexpected error");
	}
    
	
    
   public ResponseEntity<String> laboratoryRegistration(Laboratory data) {
		
		// TODO Auto-generated method stub
		boolean isAlreadyExited = laboratoryrepo.existsByLuserId(data.getLuserId());
		if(isAlreadyExited){
			 return ResponseEntity.ok("Laboratory Id Is Already Exited");
		}

		try {
		data.setPassword(SecurityUtility.passwordEncoder5().encode(data.getPassword()));
		System.out.println(data.getPassword());
		Laboratory lab= laboratoryrepo.save(data);
		if (lab != null) {
		    // Data has been saved
			return ResponseEntity.ok("true");
		} }
		catch(DataAccessException e)
		{
		    // Data saving failed
			 e.printStackTrace();
			return ResponseEntity.ok("false");
		}
		return ResponseEntity.ok("Unexpected error");
	}
   
   public ResponseEntity<String> driverRegistration(Driver data) {
		
		// TODO Auto-generated method stub
		boolean isAlreadyExited = driverrepo.existsBydriverId(data.getDriverId());
		if(isAlreadyExited){
			 return ResponseEntity.ok("Driver Id Is Already Exited");
		}
		try {
			data.setDriverpassword(SecurityUtility.passwordEncoder5().encode(data.getDriverpassword()));
			//data.setpassword(SecurityUtility.passwordEncoder3().encode("john2020"));
			System.out.println(data.getDriverpassword());
			Driver driver= driverrepo.save(data);
			if (driver != null) {
			    // Data has been saved
				return ResponseEntity.ok("true");
			} }
			catch(DataAccessException e)
			{
			    // Data saving failed
				 e.printStackTrace();
				return ResponseEntity.ok("false");
			}
			return ResponseEntity.ok("Unexpected error");		
		
	}
   public ResponseEntity<String> pharmeasyRegistration(Pharmacy data) {
			
	   // TODO Auto-generated method stub
	   System.out.println(data.getTechnicianId());
		boolean isAlreadyExited = pharmeasyrepo.existsBytechnicianId(data.getTechnicianId());
		if(isAlreadyExited){
			 return ResponseEntity.ok("pharmacy Id Is Already Exited");
		}
		try {
		data.setPassword(SecurityUtility.passwordEncoder5().encode(data.getPassword()));
		//data.setpassword(SecurityUtility.passwordEncoder3().encode("john2020"));
		System.out.println(data.getPassword());
		Pharmacy pharmacy= pharmeasyrepo.save(data);
		if (pharmacy != null) {
		    // Data has been saved
			return ResponseEntity.ok("true");
		} }
		catch(DataAccessException e)
		{
		    // Data saving failed
			 e.printStackTrace();
			return ResponseEntity.ok("false");
		}
		return ResponseEntity.ok("Unexpected error");
	}
   
   public ResponseEntity<String> adminRegistration(Admin data) {
		
		// TODO Auto-generated method stub
		boolean isAlreadyExited = adminrepo.existsByemail(data.getEmail());
		if(isAlreadyExited){
			 return ResponseEntity.ok("Admin Already Exited");
		}
		//data.setPassword(SecurityUtility.passwordEncoder5().encode(data.getPassword()));
		//System.out.println(data.getPassword());
		//adminrepo.save(data);
		//return ResponseEntity.ok("Admin Successfully registered");
		try {
			data.setPassword(SecurityUtility.passwordEncoder5().encode(data.getPassword()));
			//data.setpassword(SecurityUtility.passwordEncoder3().encode("john2020"));
			System.out.println(data.getPassword());
			Admin admin= adminrepo.save(data);
			if (admin != null) {
			    // Data has been saved
				return ResponseEntity.ok("true");
			} }
			catch(DataAccessException e)
			{
			    // Data saving failed
				 e.printStackTrace();
				return ResponseEntity.ok("false");
			}
			return ResponseEntity.ok("Unexpected error");
	}
   
   public ResponseEntity<String> patientLab(Patientlab data) {
	 
		  patientlabrepo.save(data);
		  return  ResponseEntity.ok("Patient lab report  registered");
		
   }
	
   public ResponseEntity<String> patientAmblc(Patientambulance data) {
			 
		  patientamblcrepo.save(data);
		  return  ResponseEntity.ok("Patient ambulance report  registered");
		
}
   
   public ResponseEntity<String> patientcheckup(Patientcheckup data) {
		 
		  patientcheckrepo.save(data);
		  return  ResponseEntity.ok("Patient Checkup report  registered");
		
}
   public ResponseEntity<String> patientaddpharm(Patientpharmeasy data) {
		 
		  patientpharmrepo.save(data);
		  return  ResponseEntity.ok("Pharmeasy report  registered");
		
}
   
   public ResponseEntity<String> patientappointment(Appointment data) {
		 
		  appointmentrepo.save(data);
		  return  ResponseEntity.ok("Apointment registered");
		
}
//patient list   
   
   public List<Patientform> getPatientList(){
		  List<Patientform> list =  (List<Patientform>)patientrepo.findAll();
		 
		  return list;
		 }
	 
   public List<Patientlab> getlab(){
		  List<Patientlab> list =  (List<Patientlab>)patientlabrepo.findAll();
		 
		  return list;
		 }
			
   public List<Patientpharmeasy> getpharmacy(){
		  List<Patientpharmeasy> list =  (List<Patientpharmeasy>)patientpharmrepo.findAll();
		 
		  return list;
		 }
   
   public List<Patientambulance> getambulance(){
		  List<Patientambulance> list =  (List<Patientambulance>)patientamblcrepo.findAll();
		 
		  return list;
		 }
   public List<Appointment> findDoctors() {
	 
       return appointmentrepo.findByRole("role");
   }
   
   
   public ResponseEntity<Object> userfile(PdfUpload data) {
		
	   fileRepo.save(data);
		return ResponseEntity.ok("Successfully registered");
	}

   
   public List<Patientambulance> getPatientId(String patientid) {
	   
	   System.out.println("ittrate ambulance id"+patientid);
       return patientamblcrepo.findByPatientid(patientid);	   
   }
   
	public List<Patientpharmeasy> getpharmPatientId(String patientid) {
		   
		   System.out.println("ittrate pharm id"+patientid);
	       return patientpharmrepo.findByPatientid(patientid);	   
	   }
	   
	public List<Patientlab> getlabPatientId(String patientid) {
		   
		   System.out.println("ittrate lab id"+patientid);
	    return patientlabrepo.findByPatientid(patientid);	   
	}
	   
   
   
   
   
   
   public void uploadFile(MultipartFile file) {
       // Logic to handle the uploaded file
       // Example: Save the file to a location on the server
   }
   
   /*
	 * public List<Appointment> getappointmentPatientList(){ List<Appointment> list
	 * = (List<Appointment>)appointmentrepo.findBypatientrole(id);
	 * 
	 * return list; }
	 */
}




















	/*
	 * public Object userfile(MultipartFile filename, String patId) { // TODO
	 * Auto-generated method stub fileRepo.save(data); return
	 * ResponseEntity.ok("Successfully registered"); }
	 */



	
  //login code
   
 /*  public ResponseEntity<String> doctorlogin(Doctor data) {
 		Doctor doctor = doctorrepo.findBydoctorId(data.getDoctorId());
 		if(doctor== null) {
 			return ResponseEntity.ok("Doctor does not exits");
 		}
 		else if(!doctor.getpassword().equals( data.getpassword())) {
 			return ResponseEntity.ok("Incorrect Password");
 		}
 		id = data.getDoctorId();
 		return ResponseEntity.ok("Login Successfull");
 	}*/
   
   /*public ResponseEntity<String> lablogin(Laboratory data) {
	   Laboratory laboratory = laboratoryrepo.findByLuserId(data.getLuserId());
		if(laboratory== null) {
			return ResponseEntity.ok("Lab Technician does not exits");
		}
		else if(!laboratory.getLpassword().equals( data.getLpassword())) {
			return ResponseEntity.ok("Incorrect Password");
		}
		id = data.getLuserId();
		return ResponseEntity.ok("Login Successfull");
	}
   
   public ResponseEntity<String> driverlogin(Driver data) {
	   Driver driver = driverrepo.findBydriverId(data.getDriverId());
		if(driver== null) {
			return ResponseEntity.ok("Driver does not exits");
		}
		else if(!driver.getDriverpassword().equals( data.getDriverpassword())) {
			return ResponseEntity.ok("Incorrect Password");
		}
		id = data.getDriverId();
		return ResponseEntity.ok("Login Successfull");
	}
   
   /*public ResponseEntity<String> pharmeasylogin(Pharmacy data) {
	   Pharmacy pharmeasy = pharmeasyrepo.findBytechnicianId(data.getTechnicianId());
		if(pharmeasy== null) {
			return ResponseEntity.ok("Driver does not exits");
		}
		else if(!pharmeasy.getTechpassword().equals( data.getTechpassword())) {
			return ResponseEntity.ok("Incorrect Password");
		}
		id = data.getTechnicianId();
		return ResponseEntity.ok("Login Successfull");
	}*/


       