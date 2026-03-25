package com.schedulink.hospital.dao;

import java.util.List;
import java.util.Optional;

import com.schedulink.hospital.entity.Hospital;

public interface HospitalDao {
	boolean checkEmailExists(String email);
	Hospital saveHospital(Hospital hospitalEntity);
	Hospital updateHospital(Hospital hospitalEntity);
	Optional<Hospital> getHospitalByEmailId(String emailId);
	List<Hospital> getAllHospital();
	List<Hospital> getHospitalsByAddress(String address);
}
