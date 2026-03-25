package com.schedulink.hospital.dao;

import java.util.List;
import java.util.Optional;

import com.schedulink.hospital.entity.HospitalRequest;

public interface HospitalRequestDao {
	boolean isRequestExists(String requestId);
	HospitalRequest saveHospitalRequest(HospitalRequest hospitalRequest);
	Optional<HospitalRequest> getRequestById(String requestId);
	HospitalRequest updateHospitalRequest(HospitalRequest hospitalRequest);
	void deleteHospitalRequest(String requestId);
	List<HospitalRequest> getAllRequests();
}
