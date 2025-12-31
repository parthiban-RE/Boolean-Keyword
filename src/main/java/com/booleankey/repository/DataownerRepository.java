package com.booleankey.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.booleankey.model.Dataowner;



public interface DataownerRepository extends JpaRepository<Dataowner, Integer>{
	
	    Dataowner findByName(String name);
		
	    boolean existsByemail(String email);
	    
	    Dataowner findById(long id);
	    
	    Dataowner findByEmail(String email);

		//Dataowner findByemail(String name);

		///Dataowner findByname(String name);

		
}
