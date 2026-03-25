package com.schedulink.hospital.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.schedulink.hospital.dao.RegistrationSessionDao;
import com.schedulink.hospital.dto.HospitalInfoDto;
import com.schedulink.hospital.dto.SessionDoctorDto;
import com.schedulink.hospital.entity.HospitalRequest;
import com.schedulink.hospital.entity.RegistrationSession;
import com.schedulink.hospital.entity.RequestDoctor;
import com.schedulink.hospital.entity.SessionDoctor;
import com.schedulink.hospital.util.OtpUtil;
import com.schedulink.hospital.util.SessionUtil;

@Service
public class RegistrationSessionServiceImpl implements RegistrationSessionService{
	
	@Autowired
	private RegistrationSessionDao registrationSessionDao;
	
	
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private HospitalRequestService hospitalRequestService;
	
	@Override
	public String createSession(String email) {
		String sessionId=SessionUtil.generateSessionId();
		String otp=OtpUtil.generateOtp();
		//implementing send mail here in future
		
		RegistrationSession session=RegistrationSession.builder()
										.sessionId(sessionId)
										.email(email)
										.otp(otp)
										.expiryDeadline(LocalDateTime.now().plusMinutes(5))
										.build();
		registrationSessionDao.saveSession(session);
		return sessionId;
	}
	
	@Override
	public boolean verifyOtp(String sessionId, String otp) {
	
		Optional<RegistrationSession> session=registrationSessionDao.getSession(sessionId);
		if(session.isEmpty()) {
			return false;
		}
		if(LocalDateTime.now().isAfter(session.get().getExpiryDeadline())) {
			return false;
		}
		if(!otp.equals(session.get().getOtp()))  {
			return false;
		}
		return true;
	}
	
	
	@Override
	public boolean saveInfoInSession(String sessionId, HospitalInfoDto info) {
		Optional<RegistrationSession> optionalSession=registrationSessionDao.getSession(sessionId);
		if(optionalSession.isEmpty()) {
			return false;
		}
		RegistrationSession session=optionalSession.get();
		mapper.map(info, session);
		registrationSessionDao.updateSession(session);
		return true;
	}
	
	
	@Override
	public String saveDoctorsInSession(String sessionId, List<SessionDoctorDto> doctorDtos) {
	    Optional<RegistrationSession> optionalSession = registrationSessionDao.getSession(sessionId);
	    if (optionalSession.isEmpty()) {
	        return null;
	    }

	    RegistrationSession session = optionalSession.get();

	    List<SessionDoctor> sessionDoctors = doctorDtos.stream()
	            .map(dto -> mapper.map(dto, SessionDoctor.class))
	            .collect(Collectors.toList());

	    if (session.getDoctors() == null) {
	        session.setDoctors(new ArrayList<>());
	    }

	    session.getDoctors().clear();
	    session.getDoctors().addAll(sessionDoctors);
	    registrationSessionDao.saveSession(session);

	    String response=saveRequest(session); 
	    registrationSessionDao.deleteSession(sessionId);
	    return response;
	  
	}


	private String saveRequest(RegistrationSession session) {
	    
	    
	    HospitalRequest newPendingRequest = mapper.map(session, HospitalRequest.class);
	    newPendingRequest.setDoctors(new ArrayList<>());

	    
	    List<RequestDoctor> requestDoctors = session.getDoctors()
	            .stream()
	            .map(doctor -> {
	                RequestDoctor rd = mapper.map(doctor, RequestDoctor.class);
	                rd.setRequestDoctorId(null);              
	                rd.setHospitalRequest(newPendingRequest); 
	                return rd;
	            })
	            .collect(Collectors.toList());

	    newPendingRequest.setDoctors(requestDoctors);

	    return hospitalRequestService.saveRequest(newPendingRequest).getRequestId();
	}
	
	
	
	
	
}
