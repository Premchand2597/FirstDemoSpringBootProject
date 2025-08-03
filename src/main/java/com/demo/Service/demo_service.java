package com.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Repo.demo_repo;

import jakarta.transaction.Transactional;

@Service
public class demo_service {

	@Autowired
	private demo_repo demo_r;
	
	@Transactional
    public String insertService(String name) {
		demo_r.insert(name);
	    return "success";
	}
}
