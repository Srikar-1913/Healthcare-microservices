package com.wipro.appointment.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class Patient {

	private int patientId;
	private String patientName;
	private int patientAge;
	private String gender;
	private String disease;
}
