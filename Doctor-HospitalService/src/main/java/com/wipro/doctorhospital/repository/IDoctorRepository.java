package com.wipro.doctorhospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.doctorhospital.entity.Doctor;

public interface IDoctorRepository extends JpaRepository<Doctor, Integer> {

	List<Doctor> findBySpecialization(String specialization);



}
