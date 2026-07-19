package com.exam.InsuranceService.pharmacy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.exam.InsuranceService.model.Pharmacy;
import com.exam.InsuranceService.repository.Pharmacyrepo;


public class PharmacyUserDetailsService implements UserDetailsService {

	@Autowired private Pharmacyrepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		System.out.println("email"+email);
		//email="123@gmail.com";
		Pharmacy pharmacy = repo.findByEmail(email);
	//	System.out.println(pharmacy.getEmail());
		if (pharmacy == null) {
			throw new UsernameNotFoundException("No customer found with the given email.");
		}
		System.out.println(pharmacy.getEmail());	
		return new PharamacyUserDetails(pharmacy);
		/*return new org.springframework.security.core.userdetails.User(
				"name@gmail.com",
	            "$2a$12$JHqn8YIc7Qm4yuWrb8Ctt.yesMhfLobNU9nUTpArnxDKDzg8BGGky","User"
				
	        );*/
	}

}
