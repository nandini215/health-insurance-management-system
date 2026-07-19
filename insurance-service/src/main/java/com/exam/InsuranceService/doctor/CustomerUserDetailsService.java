package com.exam.InsuranceService.doctor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.exam.InsuranceService.model.Doctor;
import com.exam.InsuranceService.repository.Doctorrepo;

public class CustomerUserDetailsService implements UserDetailsService {

	@Autowired private Doctorrepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		//="a@gmail.com";
		System.out.println("inputname"+"============="+email);
		Doctor doctor = repo.findByemail(email);
	//	System.out.println("inputname"+"============="+ doctor.getPassword());
		if (doctor == null) {
			throw new UsernameNotFoundException("No customer found with the given email.");
		}
	//	System.out.println("inputname"+"============="+ doctor.getPassword());
		return new CustomerUserDetails(doctor);
	}

}
