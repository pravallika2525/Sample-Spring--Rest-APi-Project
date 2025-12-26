package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.pricemodel;

@Repository
public interface pricerepo  extends JpaRepository<pricemodel, Integer>{

}
