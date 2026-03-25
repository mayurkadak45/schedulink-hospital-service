package com.schedulink.hospital.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import com.schedulink.hospital.dto.BookedSlotDto;
import com.schedulink.hospital.dto.EmergencySlotDto;
import com.schedulink.hospital.dto.TimeSlotDto;

public interface BookingService {
	boolean isDoctorValid(Long doctorId);
	Optional<List<TimeSlotDto>> isScheduleExists(LocalDate date, Long doctorId);
	Optional<List<TimeSlotDto>> createSchedule(Long doctorId, LocalDate date);
	Optional<List<TimeSlotDto>> generateAndSaveSlots(
	        LocalDate date,
	        Long doctorId,
	        LocalTime startTime,
	        LocalTime endTime,
	        int numberOfSlots,
	        int breakMinutes,
	        String type,
	        Double price
	);
	Optional<BookedSlotDto> bookSlot(Long slotId, String userName, String email);
	List<EmergencySlotDto> getEmergencySlots(String address);
}
