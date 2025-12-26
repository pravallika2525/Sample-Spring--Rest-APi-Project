package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.footermodel;
import com.example.demo.service.srvimpli.footerservimpli;

@RestController
@RequestMapping("api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class footercontrol {
	@Autowired
	footerservimpli fsim;
	
	@PostMapping("/insertfooter")
	public footermodel adding(@RequestBody footermodel fm) {
		return  fsim.add(fm);

	}
	
	@GetMapping("/getfooter")
	public footermodel geting() {
		return fsim.get();
	
	}

}
