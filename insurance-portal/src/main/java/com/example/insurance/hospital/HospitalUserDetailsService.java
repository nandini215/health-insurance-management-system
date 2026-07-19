package com.example.insurance.hospital;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import com.example.insurance.Repository.HospitalRepo;
import com.example.insurance.model.Hospital;

public class HospitalUserDetailsService implements UserDetailsService {

	@Autowired 
	private HospitalRepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		System.out.println("inputname"+"============="+email);
		Hospital hospital = repo.findByemail(email);
		if (hospital == null) {
			throw new UsernameNotFoundException("No hospital found with the given email.");
		}
		return new HospitalUserDetails(hospital);
	}

}
