package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.servicesec1model;
import com.example.demo.service.srvimpli.service1servimpli;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("http://localhost:4200")
public class service1control {
	@Autowired
	service1servimpli sim1;
	
	@PostMapping("/addservice1")
public servicesec1model adding(@RequestBody servicesec1model sm) {
	return sim1.add(sm);
	
}

	@GetMapping("/getservice1")
public servicesec1model getting() {
	return sim1.get();
	
}

}
