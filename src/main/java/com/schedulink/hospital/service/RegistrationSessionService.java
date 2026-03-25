package com.schedulink.hospital.service;

import java.util.List;

import com.schedulink.hospital.dto.HospitalInfoDto;
import com.schedulink.hospital.dto.SessionDoctorDto;

public interface RegistrationSessionService {
	String createSession(String email);
	boolean verifyOtp(String sessionId, String otp);
	boolean saveInfoInSession(String sessionId, HospitalInfoDto info);
	String saveDoctorsInSession(String sessionId, List<SessionDoctorDto> doctorDtos);
}
