package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.servicesec1model;
@Repository
public  interface service1repo extends JpaRepository<servicesec1model, Integer>{

}
