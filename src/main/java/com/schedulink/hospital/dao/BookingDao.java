package com.schedulink.hospital.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.schedulink.hospital.entity.Doctor;
import com.schedulink.hospital.entity.Schedule;
import com.schedulink.hospital.entity.TimeSlot;

public interface BookingDao {
	boolean isDoctorIdValid(Long doctorId);
	Doctor updateDoctor(Doctor doctor);
	Schedule updateSchedule(Schedule schedule);
	Optional<Schedule> getSchedule(LocalDate date, Long doctorId);
	boolean isSlotValid(Long slotId);
	Optional<TimeSlot> getSlotDetails(Long slotId);
	TimeSlot updateSlot(TimeSlot slot);
	Optional<Doctor> getDoctorById(Long doctorId);
	Schedule saveSchedule(Schedule schedule);
	List<TimeSlot> getEmergencyAvailableSlots();
}
