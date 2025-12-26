package com.example.demo.service.srvimpli;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.pricemodel;
import com.example.demo.repository.pricerepo;
import com.example.demo.service.priceserv;

@Service
public class priceimpli implements priceserv {
	@Autowired 
	pricerepo pr;

	@Override
	public pricemodel add(pricemodel pm) {
		return pr.save(pm);
	}

	@Override
	public pricemodel get() {
		return pr.findAll().stream().findFirst().orElse(null);
	}

}
