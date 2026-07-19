package com.exam.InsuranceService.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.Payment;

@Repository
public interface PaymentRepo extends CrudRepository<Payment, Long>{
	
	boolean existsByPatientid(String patientid);

}
