package com.schedulink.hospital.dao;

import java.util.Optional;

import com.schedulink.hospital.entity.RegistrationSession;

public interface RegistrationSessionDao {
	boolean checkSessionExists(String sessionId);
	RegistrationSession saveSession(RegistrationSession session);
	public Optional<RegistrationSession> getSession(String sessionId);
	RegistrationSession updateSession(RegistrationSession session);
	void  deleteSession(String sessionId);
}
