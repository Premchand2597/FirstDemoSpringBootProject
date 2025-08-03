package com.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Entity.demo_entity;
import com.demo.Repo.fetch_repo;

@Service
public class fetch_service {

	@Autowired
	private fetch_repo fetch_r;
	
	public List<demo_entity> fetch(){
		return fetch_r.fetchData();
	}
}
