package com.demo.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.demo.Entity.questions_entity;

@Repository
public interface getQuestion_repo extends JpaRepository<questions_entity, Long>{
	
	@Query(nativeQuery = true, value = "select * from apttitude_question limit 5")
	List<questions_entity> getQuestions();

}
