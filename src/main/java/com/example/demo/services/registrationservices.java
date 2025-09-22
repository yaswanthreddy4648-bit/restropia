package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class registrationservices {
@Autowired
registrationrepository repo;
  public String registrationadding(registration y) {
	  repo.save(y);
	  return "successfully inserted";
  }
  public String deleteregistration(int id) {
	  repo.deleteById(Id);
	  return "succesfully deleted";
  }
  public registration  getstudentdetails(int id) {
	  return repo.find
  }
  
}
