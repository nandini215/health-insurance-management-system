package com.exam.InsuranceService.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.Patientform;
 
@Repository
public interface Patientrepo extends CrudRepository<Patientform, Long>{


	Boolean existsBypatientId(String patientId);

	Patientform findBypatientId(String patientId); 

}
