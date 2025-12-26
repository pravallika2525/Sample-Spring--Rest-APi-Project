package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.pricemodel;
import com.example.demo.service.srvimpli.priceimpli;

@RestController
@RequestMapping("api/v1")
@CrossOrigin("http://localhost:4200")
public class pricecontrol {
	@Autowired 
	priceimpli pim;
	
	@PostMapping("/insertprice")
	public pricemodel adding(@RequestBody pricemodel pm) {
		return pim.add(pm);
		
	}
	
	@GetMapping("/getprice")
	public pricemodel getting() {
		return pim.get();
		
	}

}
