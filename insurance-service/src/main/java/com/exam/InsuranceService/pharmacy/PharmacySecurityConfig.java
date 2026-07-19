package com.exam.InsuranceService.pharmacy;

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
@Order(2)
public class PharmacySecurityConfig {

	@Bean
	public UserDetailsService pharmacyUserDetailsService() {
		return new PharmacyUserDetailsService();
	}

	/*@Bean
	public PasswordEncoder passwordEncoder2() {
		return NoOpPasswordEncoder.getInstance();
	}*/
	
	  @Bean
	  public PasswordEncoder passwordEncoder2() {
	    return new BCryptPasswordEncoder();
	  }

	@Bean
	public DaoAuthenticationProvider authenticationProvider2() throws Exception{
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		
		authProvider.setUserDetailsService(pharmacyUserDetailsService());
		//authProvider.setPasswordEncoder(passwordEncoder2());
		authProvider.setPasswordEncoder(passwordEncoder2());
		
		return authProvider;
	}

	@Bean
	public SecurityFilterChain filterChain2(HttpSecurity http) throws Exception {
		http.authenticationProvider(authenticationProvider2());
		System.out.println(".......RUNNING SUCCESSFULLY-pharmacy.......");
		http.antMatcher("/pharmacy/**")
			.authorizeRequests().anyRequest().authenticated()
			.and()
			.csrf().disable().cors().disable()

			.formLogin()
				.loginPage("/pharmacy/pharmacysignin")
				.usernameParameter("email")
				.loginProcessingUrl("/pharmacy/pharmacysignin")
				.defaultSuccessUrl("/pharmacy/patientpharm")
				.permitAll()
			.and()
				.logout()
					.logoutUrl("/pharmacy/logout")
					.logoutSuccessUrl("/");

		return http.build();
	}
}
