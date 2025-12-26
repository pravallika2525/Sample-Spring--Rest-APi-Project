package com.example.demo.service.srvimpli;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.footermodel;
import com.example.demo.repository.footerrepo;
import com.example.demo.service.footerserv;

@Service
public class footerservimpli implements footerserv {
@Autowired 
footerrepo fr;
	@Override
	public footermodel add(footermodel fm) {
		return fr.save(fm);
	}

	@Override
	public footermodel get() {
		return fr.findAll().stream().findFirst().orElse(null);
	}

}
