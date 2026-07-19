package com.exam.InsuranceService.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.Appointment;

@Repository
public interface Appointmentrepo extends CrudRepository<Appointment, Long>{
	
	Boolean existsBypatientid(String patientid);

	Appointment findBypatientid(String patientid); 
	
	List<Appointment> findByRole(String role);
	
    List<Appointment> findBydate(String date);

   // List<ShortlistedItem> findByShortlistedDate(LocalDate shortlistedDate);

}
