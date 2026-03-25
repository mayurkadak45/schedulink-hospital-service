package com.schedulink.hospital.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.schedulink.hospital.dao.HospitalDao;
import com.schedulink.hospital.dao.HospitalRequestDao;
import com.schedulink.hospital.dto.HospitalRequestResponseDto;
import com.schedulink.hospital.dto.RequestDoctorResponseDto;
import com.schedulink.hospital.entity.Doctor;
import com.schedulink.hospital.entity.Hospital;
import com.schedulink.hospital.entity.HospitalRequest;

@Service
public class HospitalRequestServiceImpl implements HospitalRequestService{
	
	@Autowired
	private HospitalRequestDao hospitalRequestDao;
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private HospitalDao hospitalDao;
	
	@Override
	public boolean isRequestIdExists(String requestId) {
		return hospitalRequestDao.isRequestExists(requestId);
	}
	
	
	@Override
	public HospitalRequest saveRequest(HospitalRequest request) {
		return hospitalRequestDao.saveHospitalRequest(request);
	}
	
	
	@Override
	public String getRequestStatus(String requestId) {
		return hospitalRequestDao.getRequestById(requestId).get().getStatus();
	}
	
	@Override
	public HospitalRequestResponseDto getHospitalRequestById(String requestId) {
		HospitalRequest request=hospitalRequestDao.getRequestById(requestId).get();
		List<RequestDoctorResponseDto> doctors=request.getDoctors()
													.stream()
													.map(doc->mapper.map(doc, RequestDoctorResponseDto.class))
													.toList();
		HospitalRequestResponseDto response=mapper.map(request, HospitalRequestResponseDto.class);
		response.setDoctors(doctors);
		return response;
	}
	
	
	@Override
	public List<HospitalRequestResponseDto> getAllPendingRequests(){
		List<HospitalRequest> pendingRequestEntities=hospitalRequestDao.getAllRequests()
															.stream()
															.filter(e->e.getStatus().equalsIgnoreCase("pending"))
															.toList();
		
		List<HospitalRequestResponseDto> response=pendingRequestEntities.stream()
															.map(e->{
																List<RequestDoctorResponseDto> doc=e.getDoctors()
																										.stream()
																										.map(d->mapper.map(d, RequestDoctorResponseDto.class))
																										.toList();
																
																HospitalRequestResponseDto en=mapper.map(e, HospitalRequestResponseDto.class);
																en.setDoctors(doc);
																return en;
		
															})
															.toList();
		 return response;
															
	}
	
	
	@Override
	public boolean rejectRequest(String requestId) {
		HospitalRequest request=hospitalRequestDao.getRequestById(requestId).get();
		String status=request.getStatus();
		if(status.equalsIgnoreCase("approved")) {
			return false;
		}
		request.setStatus("REJECTED");
		hospitalRequestDao.updateHospitalRequest(request);
		return true;
		
	}
	
	
	@Override
	@Transactional
	public String createHospitalFromRequest(String requestId) {
		

		HospitalRequest request=hospitalRequestDao.getRequestById(requestId).get();
		
		if(request.getStatus().equalsIgnoreCase("APPROVED")){
			throw new RuntimeException("Request is already approved");
		}
		
	    List<Doctor> doctors=request.getDoctors()
	    							.stream()
	    							.map(doc->{
	    								return Doctor.builder()
	    										.name(doc.getName())
	    										.qualifications(new ArrayList<>(doc.getQualifications()))
	    										.speciality(doc.getSpeciality())
	    										.build();
	    							})
									.toList();

	    
	    //generate password and hash it and send mail here in future
	    
	    Hospital hospital = Hospital.builder()
	            .email(request.getEmail())
	            .name(request.getName())
	            .address(request.getAddress())
	            .pincode(request.getPincode())
	            .password("default@123") 
	            .doctors(doctors)
	            .build();

	    
	    Hospital savedHospital=hospitalDao.saveHospital(hospital);
	    
	    
	    request.setStatus("APPROVED");
	    hospitalRequestDao.saveHospitalRequest(request);

	    return savedHospital.getHospitalId();
	}
	
}
