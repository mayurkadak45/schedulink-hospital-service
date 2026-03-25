package com.schedulink.hospital.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.hospital.entity.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, Long>{
	Optional<Schedule> findByDateAndDoctor_Id(LocalDate date, Long doctorId);
}
