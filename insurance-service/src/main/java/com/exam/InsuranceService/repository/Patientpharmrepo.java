package com.exam.InsuranceService.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.exam.InsuranceService.model.Patientpharmeasy;

@Repository
public interface Patientpharmrepo extends CrudRepository<Patientpharmeasy, Long>{
	
	List<Patientpharmeasy> findByPatientid(String  patientid);

}
