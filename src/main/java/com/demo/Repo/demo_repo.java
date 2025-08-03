package com.demo.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.demo.Entity.demo_entity;

import jakarta.transaction.Transactional;

public interface demo_repo extends JpaRepository<demo_entity, Integer>{

	@Transactional
	@Modifying
	@Query(nativeQuery = true, value = "INSERT INTO sec(name) VALUES(:name)")
	void insert(@Param("name") String name);

}
