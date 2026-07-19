package com.example.insurance.insuranceadmin;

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
public class AdminSecurityConfig {

	@Bean
	UserDetailsService customerUserDetailsService() {
		return new AdminUserDetailsService();
	}

	@Bean
	PasswordEncoder passwordEncoder2() {
		// return NoOpPasswordEncoder.getInstance();
		return new BCryptPasswordEncoder();
	}

	@Bean
	DaoAuthenticationProvider authenticationProvider2() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(customerUserDetailsService());
		authProvider.setPasswordEncoder(passwordEncoder2());

		return authProvider;
	}

	@Bean
	SecurityFilterChain filterChain2(HttpSecurity http) throws Exception {
		http.authenticationProvider(authenticationProvider2());

		http.authorizeHttpRequests().antMatchers("/").permitAll();

		http.antMatcher("/admin/**").authorizeHttpRequests().anyRequest().authenticated().and().csrf().disable().cors()
				.disable().formLogin().loginPage("/admin/adminlogin").usernameParameter("email")
				.loginProcessingUrl("/admin/adminlogin").defaultSuccessUrl("/admin/insurance").permitAll().and()
				.logout().logoutUrl("/admin/logout").logoutSuccessUrl("/");

		return http.build();
	}

}
