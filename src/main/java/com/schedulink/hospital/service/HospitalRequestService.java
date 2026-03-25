package com.schedulink.hospital.service;

import java.util.List;

import com.schedulink.hospital.dto.HospitalRequestResponseDto;
import com.schedulink.hospital.entity.HospitalRequest;
import com.schedulink.hospital.entity.RequestDoctor;

public interface HospitalRequestService {
	boolean isRequestIdExists(String requestId);
	HospitalRequest saveRequest(HospitalRequest request);
	String getRequestStatus(String requestId);
	HospitalRequestResponseDto getHospitalRequestById(String requestId);
	List<HospitalRequestResponseDto> getAllPendingRequests();
	boolean rejectRequest(String requestId);
	String createHospitalFromRequest(String requestId);
}
