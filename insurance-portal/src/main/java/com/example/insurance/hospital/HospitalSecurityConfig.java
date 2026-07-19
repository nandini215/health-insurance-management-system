package com.example.insurance.hospital;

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
@Order(1)
public class HospitalSecurityConfig {

	@Bean
	UserDetailsService hospitalUserDetailsService() {
		
		return new HospitalUserDetailsService();
		
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		//return NoOpPasswordEncoder.getInstance();
		return new BCryptPasswordEncoder();
	}

	@Bean
	DaoAuthenticationProvider authenticationProvider1() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(hospitalUserDetailsService());
		authProvider.setPasswordEncoder(passwordEncoder());

		return authProvider;
	}

	@Bean
	SecurityFilterChain filterChain1(HttpSecurity http) throws Exception {
		http.authenticationProvider(authenticationProvider1());

		http.authorizeHttpRequests().antMatchers("/").permitAll();

		http.antMatcher("/hospital/**")
			.authorizeHttpRequests().anyRequest().authenticated()
			.and()
			.csrf().disable().cors().disable()
			.formLogin()
				.loginPage("/hospital/login")
					.usernameParameter("email")
					.loginProcessingUrl("/hospital/login")
					.defaultSuccessUrl("/hospital/page")
				.permitAll()
			.and()
			.logout()
				.logoutUrl("/hospital/logout")
				.logoutSuccessUrl("/");

		return http.build();
	}
}


