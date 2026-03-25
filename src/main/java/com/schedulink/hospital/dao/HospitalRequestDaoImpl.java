package com.schedulink.hospital.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.hospital.entity.HospitalRequest;
import com.schedulink.hospital.repository.HospitalRequestRepository;


@Repository
public class HospitalRequestDaoImpl implements HospitalRequestDao{
	
	@Autowired
	private HospitalRequestRepository hospitalRequestRepository;
	
	@Override
	public boolean isRequestExists(String requestId) {
		return hospitalRequestRepository.existsById(requestId);
	}
	
	@Override
	public HospitalRequest saveHospitalRequest(HospitalRequest hospitalRequest) {
		return hospitalRequestRepository.saveAndFlush(hospitalRequest);
	}
	
	@Override
	public Optional<HospitalRequest> getRequestById(String requestId){
		return hospitalRequestRepository.findById(requestId);
	}
	
	@Override
	public HospitalRequest updateHospitalRequest(HospitalRequest hospitalRequest) {
		return hospitalRequestRepository.save(hospitalRequest);
	}
	
	
	@Override
	public void deleteHospitalRequest(String requestId) {
		hospitalRequestRepository.deleteById(requestId);
	}

	@Override
	public List<HospitalRequest> getAllRequests(){
		return hospitalRequestRepository.findAll();
	}
}
