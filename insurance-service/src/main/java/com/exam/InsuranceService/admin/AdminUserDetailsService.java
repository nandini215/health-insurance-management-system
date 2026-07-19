package com.exam.InsuranceService.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.exam.InsuranceService.model.Admin;
import com.exam.InsuranceService.repository.Adminrepo;

public class AdminUserDetailsService implements UserDetailsService {

	@Autowired private Adminrepo adminrepo;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		//="a@gmail.com";
		System.out.println("inputname"+"============="+email);
		Admin admin = adminrepo.findByemail(email);
		
	//	System.out.println("inputname"+"============="+ doctor.getPassword());
		
		if (admin == null) {
			throw new UsernameNotFoundException("No customer found with the given email.");
		}
	//	System.out.println("inputname"+"============="+ doctor.getPassword());
		return new AdminUserDetails(admin);
	}

}
