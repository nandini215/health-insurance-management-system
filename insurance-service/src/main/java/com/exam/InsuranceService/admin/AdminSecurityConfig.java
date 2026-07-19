package com.exam.InsuranceService.admin;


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
@Order(4)
public class AdminSecurityConfig {

	@Bean
	public UserDetailsService adminUserDetailsService() {
		
		return new AdminUserDetailsService();
		
	}

	/*
	 * @Bean public PasswordEncoder passwordEncoder() { //return
	 * NoOpPasswordEncoder.getInstance(); return new BCryptPasswordEncoder(); }
	 */

	  @Bean
	  public PasswordEncoder passwordEncoder4() {
	    return new BCryptPasswordEncoder();
	  }
	@Bean
	public DaoAuthenticationProvider authenticationProvider4() throws Exception{
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		
		authProvider.setUserDetailsService(adminUserDetailsService());
		//authProvider.setPasswordEncoder(passwordEncoder2());
		authProvider.setPasswordEncoder(passwordEncoder4());
		
		return authProvider;
	}

	
	@Bean
	public SecurityFilterChain filterChain4(HttpSecurity http) throws Exception {
		http.authenticationProvider(authenticationProvider4());
		System.out.println(".......RUNNING SUCCESSFULLY-Admin.......");
		http.antMatcher("/admin/**")
			.authorizeRequests().anyRequest().authenticated()
			.and()
			.csrf().disable().cors().disable()
			.formLogin()
				.loginPage("/admin/adminsigin")
				.usernameParameter("email")
				.loginProcessingUrl("/admin/adminsigin")
				.defaultSuccessUrl("/admin/adminview")
				.permitAll()
			.and()
				.logout()
					.logoutUrl("/admin/logout")
					.logoutSuccessUrl("/");

		return http.build();
	}

}


