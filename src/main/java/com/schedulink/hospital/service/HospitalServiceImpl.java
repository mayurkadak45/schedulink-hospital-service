package com.schedulink.hospital.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.schedulink.hospital.dao.HospitalDao;
import com.schedulink.hospital.dto.DoctorResponseDto;
import com.schedulink.hospital.dto.HospitalOverviewDto;
import com.schedulink.hospital.dto.ReviewDto;
import com.schedulink.hospital.entity.Doctor;
import com.schedulink.hospital.entity.Hospital;
import com.schedulink.hospital.entity.Review;

@Service
public class HospitalServiceImpl implements HospitalService{
	
	@Autowired
	private HospitalDao hospitalDao;
	
	@Autowired
	private ModelMapper mapper;
	
	@Override
	public boolean isEmailExists(String email) {
		return hospitalDao.checkEmailExists(email);
	}
	
	@Override
	public boolean addReview(String hospitalEmail, ReviewDto review) {

	    Hospital hospital = hospitalDao.getHospitalByEmailId(hospitalEmail).get();

	    
	    if (review.getRating() < 1 || review.getRating() > 5) {
	        return false;
	    }

	    Review reviewEntity = mapper.map(review, Review.class);

	    if (hospital.getReviews() == null) {
	        hospital.setReviews(new ArrayList<>());
	    }

	    
	    hospital.getReviews().add(reviewEntity);

	    
	    if (hospital.getTotalRating() == null) {
	        hospital.setTotalRating(0);
	    }

	    if (hospital.getTotalReviews() == null) {
	        hospital.setTotalReviews(0);
	    }

	    
	    hospital.setTotalRating(hospital.getTotalRating() + review.getRating());
	    hospital.setTotalReviews(hospital.getTotalReviews() + 1);

	    
	    double avg = (double) hospital.getTotalRating() / hospital.getTotalReviews();

	    
	    avg = Math.round(avg * 10.0) / 10.0;

	    hospital.setRating(avg);

	    
	    hospitalDao.updateHospital(hospital);

	    return true;
	}		
	
	
	@Override
	public List<DoctorResponseDto> getAllDoctorsInHospital(String emailId){
		List<Doctor> doctorsEntity=hospitalDao.getHospitalByEmailId(emailId)
												.get()
												.getDoctors();
		List<DoctorResponseDto> doctorResponse=doctorsEntity.stream()
															.map(de->{
																return mapper.map(de, DoctorResponseDto.class);
															})
															.toList();
		return doctorResponse;
	}     
	
	
	@Override
	public List<HospitalOverviewDto> getAllHospitals(){
		List<HospitalOverviewDto> hospitals=hospitalDao
												.getAllHospital()
												.stream()
												.map(he->mapper.map(he, HospitalOverviewDto.class))
												.toList();
		return hospitals;
	}
	
	
}
