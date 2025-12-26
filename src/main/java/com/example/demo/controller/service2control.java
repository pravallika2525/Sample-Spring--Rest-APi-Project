package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.servicesec2model;
import com.example.demo.service.srvimpli.service2servimpli;


	

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("http://localhost:4200")
public class service2control {
	@Autowired
	service2servimpli sim2;
	
	@PostMapping("/addservice2")
public servicesec2model adding(@RequestBody servicesec2model sm) {
	return sim2.add(sm);

	
}

	@GetMapping("/getservice2")
public servicesec2model getting() {
	return sim2.get();
	
	
}

}
