package com.exam.InsuranceService.lab;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.exam.InsuranceService.model.Laboratory;
import com.exam.InsuranceService.repository.Laboratoryrepo;


public class LabUserDetailsService implements UserDetailsService {

	@Autowired private Laboratoryrepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		System.out.println("Lab email"+email);
		//email="123@gmail.com";
		Laboratory laboratory = repo.findByEmail(email);
	//	System.out.println(pharmacy.getEmail());
		if (laboratory == null) {
			throw new UsernameNotFoundException("No customer found with the given email.");
		}
		System.out.println(laboratory.getEmail());	
		return new LabUserDetails(laboratory);
		/*return new org.springframework.security.core.userdetails.User(
				"name@gmail.com",
	            "$2a$12$JHqn8YIc7Qm4yuWrb8Ctt.yesMhfLobNU9nUTpArnxDKDzg8BGGky","User"
				
	        );*/
	}

}
