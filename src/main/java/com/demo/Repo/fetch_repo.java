package com.demo.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.demo.Entity.demo_entity;

@Repository
public interface fetch_repo extends JpaRepository<demo_entity, Integer>{

	@Query(nativeQuery = true, value = "select * from sec")
	List<demo_entity> fetchData();
}
