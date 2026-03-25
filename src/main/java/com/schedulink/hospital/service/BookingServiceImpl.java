package com.schedulink.hospital.service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.schedulink.hospital.dao.BookingDao;
import com.schedulink.hospital.dao.HospitalDao;
import com.schedulink.hospital.dto.BookedSlotDto;
import com.schedulink.hospital.dto.EmergencySlotDto;
import com.schedulink.hospital.dto.TimeSlotDto;
import com.schedulink.hospital.entity.Doctor;
import com.schedulink.hospital.entity.Schedule;
import com.schedulink.hospital.entity.TimeSlot;
import com.schedulink.hospital.util.BookingIdGenerator;

@Service
public class BookingServiceImpl implements BookingService{
	
		@Autowired
		private BookingDao bookingDao;
		
		@Autowired
		private HospitalDao hospitalDao;
		
		@Autowired
		private ModelMapper mapper;
		
		@Override
		public boolean isDoctorValid(Long doctorId) {
			return bookingDao.isDoctorIdValid(doctorId);
		}
		
		
		
		@Override
		public Optional<List<TimeSlotDto>> isScheduleExists(LocalDate date, Long doctorId) {
			Optional<Schedule> optionalSchedule=bookingDao.getSchedule(date, doctorId);
			if(optionalSchedule.isEmpty()) {
				return Optional.empty();
			}
			List<TimeSlotDto> response=mapAndSortSlots(optionalSchedule
																.get()
																.getSlots());
			return Optional.of(response);
		}
		
		
		@Override
		@Transactional
		public Optional<List<TimeSlotDto>> createSchedule(Long doctorId, LocalDate date) {
			
			Optional<Doctor> doctor=bookingDao.getDoctorById(doctorId);
			
			if(doctor.isEmpty() || bookingDao.getSchedule(date, doctorId).isPresent()) {
				return Optional.empty();
			}
			Schedule schedule = new Schedule();
		    schedule.setDate(date);
		    schedule.setDoctor(doctor.get());
	
		    
	
		    
		    return Optional.of(mapAndSortSlots(bookingDao.saveSchedule(schedule)
		    												.getSlots()));
			
		}
		
		
		@Override
		@Transactional
		public Optional<List<TimeSlotDto>> generateAndSaveSlots(
		        LocalDate date,
		        Long doctorId,
		        LocalTime startTime,
		        LocalTime endTime,
		        int numberOfSlots,
		        int breakMinutes,
		        String type,
		        Double price
		) {
	
		    
		    Schedule schedule=bookingDao.getSchedule(date, doctorId).get();
		    List<TimeSlot> existingSlots = schedule.getSlots();
	
		    
		    long slotDuration = calculateSlotDuration(startTime, endTime, numberOfSlots, breakMinutes);
		    if (slotDuration <= 0) {
		        return Optional.empty();
		    }
	
		    
		    List<TimeSlot> newSlots = createSlots(
		            startTime,
		            numberOfSlots,
		            breakMinutes,
		            slotDuration,
		            schedule,
		            existingSlots,
		            type,
		            price
		    );
	
		    if (newSlots == null) {
		        return Optional.empty(); 
		    }
	
		    
		    schedule.getSlots().addAll(newSlots);
		    bookingDao.updateSchedule(schedule);
		    
		    return Optional.of(mapAndSortSlots(schedule.getSlots()));
		}
		
		
		
		private long calculateSlotDuration(
		        LocalTime startTime,
		        LocalTime endTime,
		        int numberOfSlots,
		        int breakMinutes
		) {
			
		    long totalMinutes = Duration.between(startTime, endTime).toMinutes();
		    long totalBreakTime = (long) breakMinutes * (numberOfSlots - 1);
	
		    return (totalMinutes - totalBreakTime) / numberOfSlots;
		}
		
		
		
		private List<TimeSlot> createSlots(
		        LocalTime startTime,
		        int numberOfSlots,
		        int breakMinutes,
		        long slotDuration,
		        Schedule schedule,
		        List<TimeSlot> existingSlots,
		        String type,
		        Double price
		) {
	
		    List<TimeSlot> newSlots = new ArrayList<>();
		    LocalTime currentStart = startTime;
	
		    for (int i = 0; i < numberOfSlots; i++) {
	
		        LocalTime currentEnd = currentStart.plusMinutes(slotDuration);
	
		        
		        if (isClashing(currentStart, currentEnd, existingSlots)) {
		            return null;
		        }
	
		        
		        TimeSlot slot = TimeSlot.builder()
		                .startTime(currentStart)
		                .endTime(currentEnd)
		                .status("AVAILABLE")
		                .type(type) 
		                .schedule(schedule)
		                .price(price)
		                .build();
	
		        newSlots.add(slot);
	
		        
		        currentStart = currentEnd.plusMinutes(breakMinutes);
		    }
	
		    return newSlots;
		}
		
		
		private boolean isClashing(
		        LocalTime start,
		        LocalTime end,
		        List<TimeSlot> existingSlots
		) {
		    for (TimeSlot slot : existingSlots) {
	
		        boolean clash =
		                !(end.isBefore(slot.getStartTime()) ||
		                  start.isAfter(slot.getEndTime()));
	
		        if (clash) {
		            return true;
		        }
		    }
		    return false;
		}
		
		
		
		private List<TimeSlotDto> mapAndSortSlots(List<TimeSlot> slots) {
		    return slots.stream()
		            .sorted(Comparator.comparing(TimeSlot::getStartTime))
		            .map(slot -> mapper.map(slot, TimeSlotDto.class))
		            .toList();
		}
		
		
		@Override
		public Optional<BookedSlotDto> bookSlot(Long slotId, String userName, String email){
			Optional<TimeSlot> optionalSlot=bookingDao.getSlotDetails(slotId);
			if(optionalSlot.isEmpty() || !optionalSlot.get().getStatus().equalsIgnoreCase("AVAILABLE")) {
					return Optional.empty();
			}
			
			TimeSlot slot=optionalSlot.get();
			if(slot.getType().equalsIgnoreCase("EMERGENCY")) {
				LocalDate today=LocalDate.now();
				if (!today.equals(slot.getSchedule().getDate())) {
					return Optional.empty();
				}
			}
			String bookingId=BookingIdGenerator.generateBookingId();
			slot.setStatus("BOOKED");
			slot.setBookingId(bookingId);
			slot.setUserName(userName);
			slot.setUserEmail(email);
			TimeSlot bookedSlot=bookingDao.updateSlot(slot);
			BookedSlotDto bookedSlotDto=mapper.map(bookedSlot, BookedSlotDto.class);
			bookedSlotDto.setDate(
								bookedSlot.getSchedule()
											.getDate());
			
			return Optional.of(bookedSlotDto);
			
		}
		
		
		@Override
		public List<EmergencySlotDto> getEmergencySlots(String address) {

		    LocalDate today = LocalDate.now();
		    LocalTime now = LocalTime.now();

		    return hospitalDao
		            .getHospitalsByAddress(address)
		            .stream()
		            .flatMap(hospital -> hospital.getDoctors().stream()

		                .flatMap(doctor -> doctor.getSchedules().stream()

		                    
		                    .filter(schedule -> schedule.getDate().isEqual(today))

		                    .flatMap(schedule -> schedule.getSlots().stream()

		                        
		                        .filter(slot ->
		                                slot.getStatus().equalsIgnoreCase("AVAILABLE") &&
		                                slot.getType().equalsIgnoreCase("EMERGENCY") &&
		                                slot.getStartTime().isAfter(now)
		                        )

		                        
		                        .map(slot -> EmergencySlotDto.builder()
		                                .slotId(slot.getSlotId())
		                                .startTime(slot.getStartTime())
		                                .endTime(slot.getEndTime())
		                                .date(schedule.getDate())
		                                .hospitalName(hospital.getName())
		                                .doctorName(doctor.getName())
		                                .speciality(doctor.getSpeciality())
		                                .address(hospital.getAddress())
		                                .status(slot.getStatus())
		                                .type(slot.getType())
		                                .price(slot.getPrice())
		                                .build()
		                        )
		                    )
		                )
		            )
		            .sorted(Comparator.comparing(EmergencySlotDto::getStartTime)) 
		            .toList();
		}
		
	
	
}
