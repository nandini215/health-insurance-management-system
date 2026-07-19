package com.exam.InsuranceService.pharmacy;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.exam.InsuranceService.model.Pharmacy;

public class PharamacyUserDetails implements UserDetails {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Pharmacy pharmacy;

	public PharamacyUserDetails(Pharmacy pharmacy) {
		this.pharmacy = pharmacy;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return null;
	}

	@Override
	public String getPassword() {
		return pharmacy.getPassword();
	}

	@Override
	public String getUsername() {
		return pharmacy.getEmail();
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

}
