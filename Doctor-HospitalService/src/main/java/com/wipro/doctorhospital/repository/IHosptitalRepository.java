package com.wipro.doctorhospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.doctorhospital.entity.Hospital;

public interface IHosptitalRepository extends JpaRepository<Hospital, Integer>{

	List<Hospital> findByLocation(String location);

}
