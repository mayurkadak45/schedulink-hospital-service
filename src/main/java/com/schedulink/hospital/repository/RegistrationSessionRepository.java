package com.schedulink.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.hospital.entity.RegistrationSession;

public interface RegistrationSessionRepository extends JpaRepository<RegistrationSession, String>{

}
