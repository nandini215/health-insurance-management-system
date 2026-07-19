package com.exam.InsuranceService.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.Pharmacy;

@Repository
public interface Pharmacyrepo extends CrudRepository<Pharmacy, Long>{


	Boolean existsBytechnicianId(String technicianId);

	Pharmacy findBytechnicianId(String technicianId);
	
	public Pharmacy findByEmail(String email);

}
