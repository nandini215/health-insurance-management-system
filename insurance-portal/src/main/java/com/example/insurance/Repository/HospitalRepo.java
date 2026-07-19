package com.example.insurance.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.example.insurance.model.Hospital;

@Repository
public interface HospitalRepo extends CrudRepository<Hospital, Long>{

	Hospital findByemail(String email);
	
	 Boolean existsByemail(String email);



}
