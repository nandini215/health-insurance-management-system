package com.exam.InsuranceService.repository;


import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.Patientambulance;


@Repository
public interface Patientamblcrepo extends CrudRepository<Patientambulance, Long>{
	
	//List<Patientambulance> findByPatientid(String  Patientid);
    // Assuming ownerId is the ID you want to filter on

	List<Patientambulance> findByPatientid(String  patientid);
}
