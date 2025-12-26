package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.servicesec2model;

@Repository
public interface service2repo extends JpaRepository<servicesec2model, Integer> {

}
