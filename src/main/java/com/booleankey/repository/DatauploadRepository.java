package com.booleankey.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.booleankey.model.Dataupload;

@Repository
public interface DatauploadRepository extends JpaRepository<Dataupload, Integer>{
	
	List<Dataupload> findAll();

	Dataupload findByFileName(String filename);
	Dataupload findById(long id);

	List<Dataupload> findByOwner_id(long id);

	Optional<Dataupload> findById(Long fileId);
	
	

}
