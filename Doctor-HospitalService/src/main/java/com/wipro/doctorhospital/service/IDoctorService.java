package com.wipro.doctorhospital.service;

import java.util.List;

import com.wipro.doctorhospital.dto.DoctorDto;
import com.wipro.doctorhospital.entity.Doctor;

public interface IDoctorService {
	
	Doctor addDoctor(DoctorDto doctor);
	
	List<Doctor> getAllDoctors();
	
	Doctor getDoctorById(int doctorId);
	
	Doctor updateDoctorSpecialization(int doctorId, String specialization);
	
	List<Doctor> findDoctorsBySpecialization(String specialization);
	
	String deleteDoctor(int doctorId);

}
