package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.footermodel;

@Repository
public interface footerrepo extends JpaRepository<footermodel, Integer> {

}
