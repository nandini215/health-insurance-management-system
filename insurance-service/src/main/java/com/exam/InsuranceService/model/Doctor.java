package com.exam.InsuranceService.model;




import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.exam.InsuranceService.security.Authority;
import com.exam.InsuranceService.security.UserRole;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity

public class Doctor implements UserDetails{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JsonIgnore
	private Set<UserRole> userRoles = new HashSet<>();
	
	@Id
	private String doctorId;
	
	@Column(nullable = false, length = 30)
	private String doctorname;
	

	private String role;
	
	@Column(nullable = false, length = 10)
	private String doctorphone;
	
	@Column(nullable = false, unique = true, length = 40)	
	private String email;
	
	@Column(nullable = false)
	private String password;
	
	@Column(nullable = false)
	private String doctoraddress;
	private String doctorgender;
	
	

	public String getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}


	public String getDoctorname() {
		return doctorname;
	}


	public void setDoctorname(String doctorname) {
		this.doctorname = doctorname;
	}


	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}




	public String getDoctorphone() {
		return doctorphone;
	}




	public void setDoctorphone(String doctorphone) {
		this.doctorphone = doctorphone;
	}




	public String getemail() {
		return email;
	}




	public void setemail(String doctoremail) {
		this.email = doctoremail;
	}

	

	public void setPassword(String doctorpassword) {
		this.password = doctorpassword;
	}




	public String getDoctoraddress() {
		return doctoraddress;
	}




	public void setDoctoraddress(String doctoraddress) {
		this.doctoraddress = doctoraddress;
	}




	public String getDoctorgender() {
		return doctorgender;
	}




	public void setDoctorgender(String doctorgender) {
		this.doctorgender = doctorgender;
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		Set<GrantedAuthority> authorites = new HashSet<>();
		userRoles.forEach(ur -> authorites.add(new Authority(ur.getRole().getName())));
		
		return authorites;
	}

	public Set<UserRole> getUserRoles() {
		return userRoles;
	}
	public void setUserRoles(Set<UserRole> userRoles) {
		this.userRoles = userRoles;
	}



	@Override
	public boolean isAccountNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}




	@Override
	public boolean isAccountNonLocked() {
		// TODO Auto-generated method stub
		return true;
	}




	@Override
	public boolean isCredentialsNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}




	@Override
	public boolean isEnabled() {
		// TODO Auto-generated method stub
		return false;
	}




	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return password;
	}




	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		//return null;
		return email;
	}
	


}
