package com.schedulink.hospital.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.hospital.entity.Hospital;
import com.schedulink.hospital.repository.HospitalRepository;

@Repository
public class HospitalDaoImpl implements HospitalDao{
	
	@Autowired
	private HospitalRepository hospitalRepository;
	
	@Override
	public boolean checkEmailExists(String email) {
		return hospitalRepository.existsById(email);
	}
	
	
	@Override
	public Hospital saveHospital(Hospital hospitalEntity) {
		return hospitalRepository.save(hospitalEntity);
	}
	
	@Override
	public Hospital updateHospital(Hospital hospitalEntity) {
		return hospitalRepository.save(hospitalEntity);
	}
	
	
	@Override
	public Optional<Hospital> getHospitalByEmailId(String emailId) {
		return hospitalRepository.findById(emailId);
	}
	
	
	@Override
	public List<Hospital> getAllHospital(){
		return hospitalRepository.findAll();
	}
	
	@Override
	public List<Hospital> getHospitalsByAddress(String address){
		return hospitalRepository.findByAddressContainingIgnoreCase(address);
	}
	
}
