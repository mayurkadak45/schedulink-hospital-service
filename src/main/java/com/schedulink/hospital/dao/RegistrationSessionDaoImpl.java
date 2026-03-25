package com.schedulink.hospital.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.hospital.entity.RegistrationSession;
import com.schedulink.hospital.repository.RegistrationSessionRepository;

@Repository
public class RegistrationSessionDaoImpl implements RegistrationSessionDao{
	
	@Autowired
	private RegistrationSessionRepository registrationSessionRepository;
	
	
	@Override
	public boolean checkSessionExists(String sessionId) {
		return registrationSessionRepository.existsById(sessionId);
	}
	
	@Override
	public RegistrationSession saveSession(RegistrationSession session) {
		return registrationSessionRepository.save(session);
	}
	
	@Override
	public Optional<RegistrationSession> getSession(String sessionId) {
		return registrationSessionRepository.findById(sessionId);
	}
	
	@Override
	public RegistrationSession updateSession(RegistrationSession session) {
		return registrationSessionRepository.save(session);
	}
	
	@Override
	public void  deleteSession(String sessionId) {
		       registrationSessionRepository.deleteById(sessionId);
	}
	
	

}
