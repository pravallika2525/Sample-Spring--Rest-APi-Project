package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.faqmodel;

@Repository
public interface faqrepo extends JpaRepository<faqmodel, Integer>{

}
