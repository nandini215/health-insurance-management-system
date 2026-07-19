package com.exam.InsuranceService.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.Patientlab;


@Repository
public interface Patientlabrepo extends CrudRepository<Patientlab, Long>{

	List<Patientlab> findByPatientid(String  patientid);
}