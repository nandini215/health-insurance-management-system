package com.exam.InsuranceService.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.Laboratory;

@Repository
public interface Laboratoryrepo extends CrudRepository<Laboratory, Long>{


	Boolean existsByLuserId(String luserId);

	Laboratory findByLuserId(String luserId); 
	
	public Laboratory findByEmail(String email);

}
