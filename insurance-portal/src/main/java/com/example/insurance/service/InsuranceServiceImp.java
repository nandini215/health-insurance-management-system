package com.example.insurance.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.insurance.Repository.Adminrepo;
import com.example.insurance.Repository.HospitalRepo;
import com.example.insurance.Repository.PolicyRepo;
import com.example.insurance.model.Admin;
import com.example.insurance.model.Hospital;
import com.example.insurance.model.Policy;
import com.example.insurance.utility.SecurityUtility;

@Service
public class InsuranceServiceImp {
	
	@Autowired
	private HospitalRepo hospitalRepo;
	
	@Autowired
	private Adminrepo adminrepo;
	
	@Autowired
	private PolicyRepo policyRepo;
	
	
	 public ResponseEntity<String> hospitalRegistration(Hospital data) {
			
			// TODO Auto-generated method stub
			boolean isAlreadyExited = hospitalRepo.existsByemail(data.getEmail());
			if(isAlreadyExited){
				 return ResponseEntity.ok("Hospital Id Is Already Exited");
			}
			
			data.setPassword(SecurityUtility.passwordEncoder3().encode(data.getPassword()));
			//data.setpassword(SecurityUtility.passwordEncoder3().encode("john2020"));
			System.out.println(data.getPassword());
			hospitalRepo.save(data);
			return ResponseEntity.ok("Hospital Successfully registered");
		}
	 
	 public ResponseEntity<String> adminRegistration(Admin data) {
			
			// TODO Auto-generated method stub
			boolean isAlreadyExited = adminrepo.existsByemail(data.getEmail());
			if(isAlreadyExited){
				 return ResponseEntity.ok("Admin Id Is Already Exited");
			}
			
			data.setPassword(SecurityUtility.passwordEncoder3().encode(data.getPassword()));
			//data.setpassword(SecurityUtility.passwordEncoder3().encode("john2020"));
			System.out.println(data.getPassword());
			adminrepo.save(data);
			return ResponseEntity.ok("Admin Successfully registered");
		}

	 public ResponseEntity<String> addpolicy(Policy data) {
		 
		 policyRepo.save(data);
		  return  ResponseEntity.ok("Policy Created");
		
  }
}
