package com.wipro.patient.service;

import java.util.List;

import com.wipro.patient.dto.PatientDto;
import com.wipro.patient.entity.Patient;

public interface IPatientService {
	
	Patient addPatient(PatientDto patient);
	
	List<Patient> getAllPatients();
	
	Patient getPatientById(int patientId);
	
	List<Patient> findPatientsByDisease(String disease);
	
	List<Patient> getPatientsByGender(String gender);
	
	List<Patient> getPatientsByAge(int PatientAge);
	
	String deletePatient(int patientId);
}
