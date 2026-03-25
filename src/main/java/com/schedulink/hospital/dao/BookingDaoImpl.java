package com.schedulink.hospital.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.hospital.entity.Doctor;
import com.schedulink.hospital.entity.Schedule;
import com.schedulink.hospital.entity.TimeSlot;
import com.schedulink.hospital.repository.DoctorRepository;
import com.schedulink.hospital.repository.HospitalRepository;
import com.schedulink.hospital.repository.ScheduleRepository;
import com.schedulink.hospital.repository.TimeSlotRepository;


@Repository
public class BookingDaoImpl implements BookingDao{
	
	@Autowired
	private DoctorRepository doctorRepository;
	
	@Autowired
	private ScheduleRepository scheduleRepository;
	
	@Autowired
	private TimeSlotRepository timeSlotRepository;
	
	
	
	@Override
	public boolean isDoctorIdValid(Long doctorId) {
		return doctorRepository.existsById(doctorId);
	}
	
	@Override
	public Doctor updateDoctor(Doctor doctor) {
		return doctorRepository.save(doctor);
	}
	
	@Override
	public Schedule updateSchedule(Schedule schedule) {
		return scheduleRepository.save(schedule);
	}
	
	@Override
	public Schedule saveSchedule(Schedule schedule) {
		return scheduleRepository.save(schedule);
	}
	
	
	@Override
	public Optional<Schedule> getSchedule(LocalDate date, Long doctorId){
		return scheduleRepository.findByDateAndDoctor_Id(date, doctorId);
	}
	
	
	@Override
	public boolean isSlotValid(Long slotId) {
		return timeSlotRepository.existsById(slotId);
	}
	
	@Override
	public Optional<TimeSlot> getSlotDetails(Long slotId) {
		return timeSlotRepository.findById(slotId);
	}
	
	@Override
	public TimeSlot updateSlot(TimeSlot slot) {
		return timeSlotRepository.save(slot);
	}
	
	@Override
	public Optional<Doctor> getDoctorById(Long doctorId) {
		return doctorRepository.findById(doctorId);
	}
	
	@Override
	public List<TimeSlot> getEmergencyAvailableSlots(){
		return timeSlotRepository.findByTypeAndStatus("EMERGENCY", "AVAILABLE");
	}

}
