package com.schedulink.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.hospital.entity.HospitalRequest;

public interface HospitalRequestRepository extends JpaRepository<HospitalRequest, String>{

}
