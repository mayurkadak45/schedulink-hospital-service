package com.schedulink.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.hospital.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long>{

}
