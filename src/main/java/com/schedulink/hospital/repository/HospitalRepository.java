package com.schedulink.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.hospital.entity.Hospital;

public interface HospitalRepository extends JpaRepository<Hospital, String>{
	List<Hospital> findByAddressContainingIgnoreCase(String address);
}