package com.schedulink.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.hospital.dto.ApiResponse;
import com.schedulink.hospital.dto.HospitalRequestResponseDto;
import com.schedulink.hospital.dto.MessageResponse;
import com.schedulink.hospital.service.HospitalRequestService;

@RestController
@RequestMapping("/schedulink/api/hospital/request")
public class PendingRequestController {
	
	@Autowired
	private HospitalRequestService hospitalRequestService;
	
	@GetMapping("status/{requestId}")
    public ResponseEntity<?> getRequestStatus(@PathVariable String requestId) {
        
		boolean isRequestIdvalid=hospitalRequestService.isRequestIdExists(requestId);
		if(!isRequestIdvalid) {
			return ResponseEntity.status(404).body(new MessageResponse("Invalid Request Id"));
		}
		String status=hospitalRequestService.getRequestStatus(requestId);
		return ResponseEntity.status(200).body(new ApiResponse("Status retrived successfully", status));
		
	}
	
	
	@GetMapping("get-request/{requestId}")
    public ResponseEntity<?> getHospitalRequestById(@PathVariable String requestId) {
		boolean isRequestIdvalid=hospitalRequestService.isRequestIdExists(requestId);
		if(!isRequestIdvalid) {
			return ResponseEntity.status(404).body(new MessageResponse("Invalid Request Id"));
		}
		HospitalRequestResponseDto response=hospitalRequestService.getHospitalRequestById(requestId);
		return ResponseEntity.status(200).body(new ApiResponse("Request retrived successfully", response));
    }
	
	@GetMapping("get-all-pending-requests")
    public ResponseEntity<?> getPendingRequests() {
		List<HospitalRequestResponseDto> response=hospitalRequestService.getAllPendingRequests();
		return ResponseEntity.status(200).body(new ApiResponse(response.size()+" requests retrived successfully", response));
    }
	
	@PostMapping("reject-request-by-id/{requestId}")
	public ResponseEntity<MessageResponse> deleteRequestById(@PathVariable String requestId){
		boolean isRequestIdValid=hospitalRequestService.isRequestIdExists(requestId);
		if(!isRequestIdValid) {
			return ResponseEntity.status(404).body(new MessageResponse("Invalid Request Id"));
		}
		boolean response=hospitalRequestService.rejectRequest(requestId);
		if(!response) {
			return ResponseEntity.status(404).body(new MessageResponse("This request cannot be deleted"));
		}
		return ResponseEntity.status(200).body(new MessageResponse("Request rejected successfully"));
	}
	
	
	@PostMapping("/approve-request-by-id/{requestId}")
    public ResponseEntity<?> createHospitalFromRequest(@PathVariable String requestId) {
		boolean isRequestIdValid=hospitalRequestService.isRequestIdExists(requestId);
		if(!isRequestIdValid) {
			return ResponseEntity.status(404).body(new MessageResponse("Invalid Request Id"));
		}
		String uid=hospitalRequestService.createHospitalFromRequest(requestId);
		return ResponseEntity.status(200).body(new ApiResponse("Hospital requst approved successfully", uid));
    }
}
