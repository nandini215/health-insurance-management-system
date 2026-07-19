package com.exam.InsuranceService.lab;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;



@Configuration
@Order(3)
public class LabSecurityConfig {

	@Bean
	public UserDetailsService labUserDetailsService() {
		return new LabUserDetailsService();
	}

	/*@Bean
	public PasswordEncoder passwordEncoder2() {
		return NoOpPasswordEncoder.getInstance();
	}*/
	
	  @Bean
	  public PasswordEncoder passwordEncoder3() {
	    return new BCryptPasswordEncoder();
	  }

	@Bean
	public DaoAuthenticationProvider authenticationProvider3() throws Exception{
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		
		authProvider.setUserDetailsService(labUserDetailsService());
		//authProvider.setPasswordEncoder(passwordEncoder2());
		authProvider.setPasswordEncoder(passwordEncoder3());
		
		return authProvider;
	}

	@Bean
	public SecurityFilterChain filterChain3(HttpSecurity http) throws Exception {
		http.authenticationProvider(authenticationProvider3());
		System.out.println(".......RUNNING SUCCESSFULLY-Laboratory.......");
		http.antMatcher("/lab/**")
			.authorizeRequests().anyRequest().authenticated()
			.and()
			.csrf().disable().cors().disable()
			.formLogin()
				.loginPage("/lab/labusersignin")
				.usernameParameter("email")
				.loginProcessingUrl("/lab/labusersignin")
				.defaultSuccessUrl("/lab/addlabpatient")
				.permitAll()
			.and()
				.logout()
					.logoutUrl("/lab/logout")
					.logoutSuccessUrl("/");

		return http.build();
	}
}
