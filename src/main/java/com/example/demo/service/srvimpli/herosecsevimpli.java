package com.example.demo.service.srvimpli;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.herosec1;
import com.example.demo.repository.herosecrepo;
import com.example.demo.service.herosecserv;

@Service
public class herosecsevimpli implements herosecserv {
	@Autowired
	herosecrepo hr;

	@Override
	public herosec1 add(herosec1 h) {
		
		return hr.save(h);
	}

	@Override
	public herosec1 get() {
		return hr.findAll().stream().findFirst().orElse(null);
	}

}
