package com.example.insurance.service;

import org.springframework.http.ResponseEntity;

import com.example.insurance.model.Hospital;


public interface InsuranceService {
	
	public ResponseEntity<String> hospitalRegistration(Hospital data);


}
