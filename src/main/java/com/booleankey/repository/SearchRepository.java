package com.booleankey.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.booleankey.model.Searchfile;

public interface SearchRepository extends JpaRepository<Searchfile, Long>{

	List<Searchfile> findByOwnerid(long ownerid);

	Searchfile findByid(long id);

	

	List<Searchfile> findByUserAndStatus(long id, String string);

	List<Searchfile> findByUser_id(long id);

	List<Searchfile> findByStatus(String string);

	//List<Searchfile> findByUserAndStatus(long id, String string);
	

}
