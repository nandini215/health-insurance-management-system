package com.exam.InsuranceService.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.Patientcheckup;


@Repository
public interface Patientcheckrepo extends CrudRepository<Patientcheckup, Long>{
	    @Query("FROM Patientcheckup e")
		List<Patientcheckup> getAllPatientcheckupData();
		
	    
	    Patientcheckup findByPatientid(String patientid);
	    
	    Patientcheckup findByPatientidAndId(String patientid,Long id);
	    
	    //Optional<Patientcheckup> findById(Long id);
	    
	

}
