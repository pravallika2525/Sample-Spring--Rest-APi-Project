package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.example.demo.models.navbar;
import com.example.demo.service.srvimpli.navimpli;

@RestController
@RequestMapping("api/v1")
@CrossOrigin("http://localhost:4200")
public class navcontrol {
	@Autowired
	navimpli ni;
	
	@PostMapping("/add")
	public navbar adding(@RequestBody navbar nb) {
		return ni.addnavdet(nb);
	}
	
	
		
	
	@GetMapping("/gett")
	public navbar getdata()
	{
		return ni.getdata();
		
	}

}
