package com.schedulink.hospital.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.hospital.dto.ApiResponse;
import com.schedulink.hospital.dto.BookSlotRequestDto;
import com.schedulink.hospital.dto.BookedSlotDto;
import com.schedulink.hospital.dto.EmergencySlotDto;
import com.schedulink.hospital.dto.MessageResponse;
import com.schedulink.hospital.dto.SlotGenerationRequestDto;
import com.schedulink.hospital.dto.TimeSlotDto;
import com.schedulink.hospital.service.BookingService;

@RestController
@RequestMapping("schedulink/api/hospital/booking")
public class BookingController {

		@Autowired
		private BookingService bookingService;
		
		@GetMapping("/slots/{doctorId}/{date}")
	    public ResponseEntity<?> getScheduleSlots(
	            @PathVariable String date,
	            @PathVariable Long doctorId
	    ) {
	        LocalDate localDate = LocalDate.parse(date); 
	
	        Optional<List<TimeSlotDto>> response = bookingService.isScheduleExists(localDate, doctorId);
	
	        if (response.isEmpty()) {
	            return ResponseEntity.status(404).body(new MessageResponse("Schedule not found or invalid input"));
	        }
	
	        return ResponseEntity.status(200).body(new ApiResponse("Schedule fetched successfully", response.get()));
	    }
		
		
		
		
		@PostMapping("/create/{doctorId}/{date}")
	    public ResponseEntity<?> createSchedule(
	            @PathVariable Long doctorId,
	            @PathVariable String date
	    ) {
	
	        LocalDate localDate = LocalDate.parse(date); 
	
	        Optional<List<TimeSlotDto>> optionalSchedule = bookingService.createSchedule(doctorId, localDate);
	                
	
	        if (optionalSchedule.isEmpty()) {
	            return ResponseEntity.status(400).body(new MessageResponse("Doctor doesn't exists or schedule already exists"));
	        }
	
	        return ResponseEntity.status(200).body(new ApiResponse("Schedule created successfully", optionalSchedule.get()));
	                
	    }
		
		
		
		@PostMapping("/generate-slots")
	    public ResponseEntity<?> generateSlots(
	            @RequestBody SlotGenerationRequestDto request
	    ) {
	
	        Optional<List<TimeSlotDto>> response =
	                bookingService.generateAndSaveSlots(
	                        request.getDate(),
	                        request.getDoctorId(),
	                        request.getStartTime(),
	                        request.getEndTime(),
	                        request.getNumberOfSlots(),
	                        request.getBreakMinutes(),
	                        request.getType(),
	                        request.getPrice()
	                );
	
	        if (response.isEmpty()) {
	            return ResponseEntity.status(400).body(new MessageResponse("Invalid input, schedule not found, or slot clash detected"));
	        }
	
	        return ResponseEntity.status(200).body(new ApiResponse("Slots generated successfully", response.get()));
	    }
		
		
		
		@PostMapping("/book-slot")
	    public ResponseEntity<?> bookSlot(@RequestBody BookSlotRequestDto request) {
	
	        Optional<BookedSlotDto> response =
	                bookingService.bookSlot(
	                        request.getSlotId(),
	                        request.getUserName(),
	                        request.getEmail()
	                );
	
	        if(response.isEmpty()) {
	        	return ResponseEntity.status(400).body(new MessageResponse("Request cannot be fullfilled"));
	        }
	        return ResponseEntity.status(200).body(new ApiResponse("Slot is booked successfully", response.get()));
	    }
		
		
		@GetMapping("get-emergency-slots/{address}")
		public ResponseEntity<ApiResponse<List<EmergencySlotDto>>> getEmergencySlots(@PathVariable String address){
			List<EmergencySlotDto> response=bookingService.getEmergencySlots(address);
			return ResponseEntity
					.status(200)
					.body(
						new ApiResponse(
								response.size()+" emergency slots found",
								response));
		}
	
}
