package com.booleankey.config;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.booleankey.service.DataownerSecurityService;





@Configuration
@SpringBootConfiguration
@Order(3)
public class DataownerSecurityConfig {

	@Bean
	public UserDetailsService dataownerDetailsService() {
		return new DataownerSecurityService();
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
	public DaoAuthenticationProvider authenticationProvider3() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(dataownerDetailsService());
		//authProvider.setPasswordEncoder(passwordEncoder2());
		authProvider.setPasswordEncoder(passwordEncoder3());
		return authProvider;
	}

	@Bean
	public SecurityFilterChain filterChain3(HttpSecurity http) throws Exception {
		http.authenticationProvider(authenticationProvider3());

		http.antMatcher("/dataowner/**")
			.authorizeRequests().anyRequest().authenticated()
			.and()
			.csrf().disable().cors().disable()
			.formLogin()
				.loginPage("/ownerlogin")
				.usernameParameter("email")
				.loginProcessingUrl("/dataowner/ownerlogin")
				.defaultSuccessUrl("/ownerindex")
				.permitAll()
			.and()
				.logout()
					.logoutUrl("/dataowner/logout")
					.logoutSuccessUrl("/");

		return http.build();
	}
}