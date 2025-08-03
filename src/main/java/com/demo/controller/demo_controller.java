package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.demo.Entity.demo_entity;
import com.demo.Entity.questions_entity;
import com.demo.Service.GetQues_Service;
import com.demo.Service.demo_service;
import com.demo.Service.fetch_service;

@Controller
public class demo_controller {
	
	@Autowired
	private demo_service demo_ser;
	
	@Autowired
	private fetch_service fetch_ser;
	
	@Autowired
	private GetQues_Service GetQues_Serv;

	@GetMapping("/")
	public String getForm() {
		return "insert";
	}
	
	@PostMapping("insertQuestionsData")
	public ResponseEntity<String> AddQuestionsData(@RequestParam String name) {
		System.out.println(name);
	    String result = demo_ser.insertService(name);
	    if ("success".equals(result)) {
	        return ResponseEntity.ok("Questions inserted successfully.");
	    } else {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to insert questions.");
	    }
	}
	
	@GetMapping("/getData")
	@ResponseBody
	public List<demo_entity> getData(){
		return fetch_ser.fetch();
	}
	
	@GetMapping("/getQ")
	public String openQuestionPage() {
		return "questionPage";
	}
	
	@GetMapping("/fetchFirstRoundQues")
	@ResponseBody
	public List<questions_entity> fetchQ(){
		return GetQues_Serv.getQ();
	}

}
