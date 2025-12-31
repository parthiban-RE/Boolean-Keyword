package com.booleankey.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.booleankey.model.User;


@Repository
public interface UserRepository extends JpaRepository<User, Integer>{
	
	    User findByUsername(String username);
		
	    boolean existsByemail(String email);
	    
	    User findById(long id);
	    
		User findByEmail(String email);
}