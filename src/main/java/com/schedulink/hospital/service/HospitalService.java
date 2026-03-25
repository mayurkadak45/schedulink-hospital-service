package com.schedulink.hospital.service;

import java.util.List;

import com.schedulink.hospital.dto.DoctorResponseDto;
import com.schedulink.hospital.dto.HospitalOverviewDto;
import com.schedulink.hospital.dto.ReviewDto;

public interface HospitalService {
	boolean isEmailExists(String email);
	boolean addReview(String hospitalEmail, ReviewDto review);
	List<DoctorResponseDto> getAllDoctorsInHospital(String emailId);
	List<HospitalOverviewDto> getAllHospitals();
}
