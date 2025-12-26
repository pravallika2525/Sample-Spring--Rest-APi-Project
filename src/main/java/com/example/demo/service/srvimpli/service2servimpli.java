package com.example.demo.service.srvimpli;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.servicesec2model;
import com.example.demo.repository.service2repo;
import com.example.demo.service.service2serv;

@Service
public class service2servimpli implements service2serv {
	@Autowired
	service2repo sr2;

	@Override
	public servicesec2model add(servicesec2model sm) {
		return sr2.save(sm);
	}

	@Override
	public servicesec2model get() {
		return sr2.findAll().stream().findFirst().orElse(null);
	}

}
