package com.example.insurance.Repository;

//import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.insurance.model.ClaimData;

//import java.util.List;

//import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
//public interface ClaimRepo extends CrudRepository<ClaimData, Long>{
public interface ClaimRepo extends JpaRepository<ClaimData, Long> {
	void findById(long patId);

	//ClaimData findByPatientid(String patientid);

	ClaimData findByPatientid(String patId);
	
//	List<ClaimData> findTopByOrderByCreatedAtDesc(Pageable pageable);
	
	 ClaimData findTopByPatientidOrderByIdDesc(String patientid);
	
}
