package com.booleankey.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.booleankey.model.Dataowner;
import com.booleankey.model.DataownerDetails;
import com.booleankey.repository.DataownerRepository;




	@Service
	public class DataownerSecurityService implements UserDetailsService{
		
		@Autowired 
		private DataownerRepository datarepo;

		@Override
		public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
			
			System.out.println("email....."+email);
			Dataowner data = datarepo.findByEmail(email);
			
			if (data == null) {
				throw new UsernameNotFoundException("No user found with the given email");
			}
			
			return new DataownerDetails(data);
		}
		
	}


