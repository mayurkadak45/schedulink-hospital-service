package com.schedulink.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.hospital.dto.ApiResponse;
import com.schedulink.hospital.dto.DoctorResponseDto;
import com.schedulink.hospital.dto.HospitalOverviewDto;
import com.schedulink.hospital.dto.MessageResponse;
import com.schedulink.hospital.dto.ReviewDto;
import com.schedulink.hospital.service.HospitalService;

@RestController
@RequestMapping("schedulink/api/hospital/service")
public class HospitalController {
	
	@Autowired
	private HospitalService hospitalService;
	
	
	@PostMapping("review/{hospitalEmail}")
    public ResponseEntity<MessageResponse> addReview(
            @PathVariable String hospitalEmail,
            @RequestBody ReviewDto reviewDto) {

        boolean isEmailValid=hospitalService.isEmailExists(hospitalEmail);
        
        if(!isEmailValid) {
        	return ResponseEntity.status(404).body(new MessageResponse("Hospital email id does not exists"));
        }
        
        boolean response=hospitalService.addReview(hospitalEmail, reviewDto);
        
        if(!response) {
        	return ResponseEntity.status(404).body(new MessageResponse("Review submission failed"));
        }
        
        return ResponseEntity.status(200).body(new MessageResponse("Review submitted successfully"));
    }
	
	
	@GetMapping("get-doctors/{emailId}")
    public ResponseEntity<?> getAllDoctors(@PathVariable String emailId) {
		boolean isValidEmail=hospitalService.isEmailExists(emailId);
		if(!isValidEmail) {
			return ResponseEntity.status(404).body(new MessageResponse("Invalid hospital id"));
		}
		List<DoctorResponseDto> response=hospitalService.getAllDoctorsInHospital(emailId);
		return ResponseEntity.status(200).body(new ApiResponse(response.size()+" doctors fetched successfully", response));
    }
	
	
	@GetMapping("get-all-hospitals")
	public ResponseEntity<ApiResponse<List<HospitalOverviewDto>>> getAllHospitals(){
		List<HospitalOverviewDto> response=hospitalService.
													getAllHospitals();
		return ResponseEntity.status(200).body(new ApiResponse(response.size()+" hospitals fetched successfully", response));
	}
	

}
