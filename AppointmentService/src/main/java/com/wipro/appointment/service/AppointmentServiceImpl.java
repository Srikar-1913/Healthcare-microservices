package com.wipro.appointment.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.wipro.appointment.dto.AppointmentDto;
import com.wipro.appointment.entity.Appointment;
import com.wipro.appointment.repository.IAppointmentRepository;
import com.wipro.appointment.vo.Doctor;
import com.wipro.appointment.vo.Patient;

@Service
public class AppointmentServiceImpl implements IAppointmentService {

	@Autowired
	private IAppointmentRepository appointmentRepo;

	@Autowired
	private RestTemplate restTemplate;

	private Appointment mapToAppointment(AppointmentDto appointment) {
		Appointment a = new Appointment();
		a.setAppointmentDate(appointment.getAppointmentDate());
		a.setStatus(appointment.getStatus());
		return a;
	}

	@Override
	public Appointment bookAppointment(AppointmentDto appointment) {

		String doctorUrl = "http://localhost:8082/doctors/getDoctorById/" + appointment.getDoctorId();
		String patientUrl = "http://localhost:8081/patients/getById/" + appointment.getPatientId();

		Doctor doctor = restTemplate.getForObject(doctorUrl, Doctor.class);
		Patient patient = restTemplate.getForObject(patientUrl, Patient.class);
		

		if (doctor == null || patient == null) {
			throw new RuntimeException("Doctor or Patient not found");
		}

		return appointmentRepo.save(mapToAppointment(appointment));
	}

	@Override
	public List<Appointment> getAllAppointments() {
		return appointmentRepo.findAll();
	}

	@Override
	public Appointment getAppointmentById(int appointmentId) {
		return appointmentRepo.findById(appointmentId)
				.orElseThrow(() -> new RuntimeException("Appointment Id not Found"));
	}

	@Override
	public List<Appointment> getAppointmentsByDate(LocalDate appointmentDate) {
		return appointmentRepo.findByAppointmentDate(appointmentDate);
	}

	@Override
	public List<Appointment> getAppointmentsByStatus(String status) {
		return appointmentRepo.findByStatus(status);
	}

	@Override
	public Appointment updateAppointmentStatus(int appointmentId, String status) {
		Appointment a = appointmentRepo.findById(appointmentId)
				.orElseThrow(() -> new RuntimeException("Appointment Id not Found"));

		a.setStatus(status);
		return appointmentRepo.save(a);
	}

	@Override
	public String cancelAppointment(int appointmentId) {
		if (!appointmentRepo.existsById(appointmentId)) {
			throw new RuntimeException("Appointment Id not Found");
		}
		appointmentRepo.deleteById(appointmentId);
		return "Appointment cancelled successfully";
	}

	
}