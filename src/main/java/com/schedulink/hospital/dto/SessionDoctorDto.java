package com.schedulink.hospital.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionDoctorDto {
	private String name;
	private String speciality;
	private List<String> qualifications;
}
