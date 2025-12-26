package com.example.demo.service.srvimpli;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.faqmodel;
import com.example.demo.repository.faqrepo;
import com.example.demo.service.faqserv;

@Service
public class faqservimpli implements faqserv {
	@Autowired
	faqrepo fr;

	@Override
	public faqmodel addfaq(faqmodel faq) {
		return fr.save(faq);
	}

	@Override
	public faqmodel getfaq() {
		return fr.findAll().stream().findFirst().orElse(null);
	}

}
