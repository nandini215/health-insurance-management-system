package com.example.insurance.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.insurance.model.Admin;



@Repository
public interface Adminrepo extends CrudRepository<Admin, Long>{

	Admin findByemail(String email);
	
	 Boolean existsByemail(String email);

}
