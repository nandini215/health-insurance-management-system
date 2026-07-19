package com.example.insurance.insuranceadmin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.example.insurance.Repository.Adminrepo;
import com.example.insurance.model.Admin;


public class AdminUserDetailsService implements UserDetailsService {

	@Autowired private Adminrepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		System.out.println("inputname"+"============="+email);
		Admin admin = repo.findByemail(email);
		if (admin == null) {
			throw new UsernameNotFoundException("No hospital found with the given email.");
		}
		return new AdminUserDetails(admin);
	}

}
