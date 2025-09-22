package com.example.demo.cotroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.services.registrationservices;
@RestController
@RequestMapping("/api/v1")
public class registrationcontroller {
	@Autowired
	registrationservices service;
	@postmapping("/registration")
	public String registrationadding(registration y) {
		return service.registrationadding(y);
	}
	@DeleteMapping("/delete/{id}")
public String deletestudent(int id) {
	return service.deleteregistration(id)
}
	@GetMapping("/getstudent/{id}")
	public registration getregistration() {
		return service.getstudentdetails(id)
	}
	@GetMapping("/getall")
	public list <student> getall(){
		return service.getallregistration();
	}
}
