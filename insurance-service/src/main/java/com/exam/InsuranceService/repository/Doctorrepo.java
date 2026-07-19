package com.exam.InsuranceService.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.Doctor;


@Repository
public interface Doctorrepo extends CrudRepository<Doctor, String>{


   Boolean existsBydoctorId(String doctorId);

	Doctor findBydoctorId(String doctorId); 

	Doctor findByemail(String doctoremail);
	

}
