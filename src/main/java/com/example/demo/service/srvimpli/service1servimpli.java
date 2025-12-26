package com.example.demo.service.srvimpli;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.servicesec1model;
import com.example.demo.repository.service1repo;
import com.example.demo.service.service1serv;

@Service
public class service1servimpli implements service1serv {
	@Autowired
	service1repo sr1;

	@Override
	public servicesec1model add(servicesec1model sm) {
		return sr1.save(sm);
	}

	@Override
	public servicesec1model get() {
		return sr1.findAll().stream().findFirst().orElse(null);
	}

}
