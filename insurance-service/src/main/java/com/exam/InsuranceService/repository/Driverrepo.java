package com.exam.InsuranceService.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.Driver;

@Repository
public interface Driverrepo extends CrudRepository<Driver, Long>{
	Boolean existsBydriverId(String driverId);

	Driver findBydriverId(String driverId); 
}
