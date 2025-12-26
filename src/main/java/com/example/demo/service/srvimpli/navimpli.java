package com.example.demo.service.srvimpli;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.navbar;
import com.example.demo.repository.navrepo;
import com.example.demo.service.navserv;

@Service
public class navimpli implements navserv {
@Autowired
navrepo nv;
	@Override
	public navbar addnavdet(navbar nb) {
		return nv.save(nb);
	}

	

	@Override
	public com.example.demo.models.navbar getdata(){
return nv.findAll().stream().findFirst().orElse(null);
}
	
	
}
