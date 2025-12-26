package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.faqmodel;
import com.example.demo.service.srvimpli.faqservimpli;

@RestController
@RequestMapping("api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class faqcontrol {
	@Autowired 
	faqservimpli farep;
	
@PostMapping("/insertfaq")
	public faqmodel add(@RequestBody faqmodel faq) {
		return  farep.addfaq(faq);
		}

@GetMapping("/getfaq")
public faqmodel get(faqmodel faq) {
	return  farep.getfaq();
	}

}
