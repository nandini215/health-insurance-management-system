package com.exam.InsuranceService.repository;

import org.springframework.data.repository.CrudRepository;

import com.exam.InsuranceService.model.Admin;

public interface Adminrepo extends CrudRepository<Admin, Integer>{
	

	   Boolean existsByemail(String email);


		Admin findByemail(String email);

}
