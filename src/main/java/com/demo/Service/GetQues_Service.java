package com.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Entity.questions_entity;
import com.demo.Repo.getQuestion_repo;

@Service
public class GetQues_Service {
	
	@Autowired
	private getQuestion_repo getQuestion_rep;

	public List<questions_entity> getQ(){
		return getQuestion_rep.getQuestions();
	}
}
