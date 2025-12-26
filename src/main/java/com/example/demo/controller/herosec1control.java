package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.herosec1;
import com.example.demo.service.srvimpli.herosecsevimpli;

@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("api/v1")
public class herosec1control {
	@Autowired
	herosecsevimpli hri;
	
	@PostMapping("/addherosec")
	public herosec1 adding(@RequestBody herosec1 h) {
		return hri.add(h);
	}
	
@GetMapping("/getherosec")
	public herosec1 getting() {
		return hri.get();
		
	}
}
