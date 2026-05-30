package com.wipro.appointment.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class Doctor {
	private int doctorId;
	private String doctorName;
	private String specialization;
	private String phone;
}
