package com.schedulink.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.hospital.entity.TimeSlot;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long>{
	List<TimeSlot> findByTypeAndStatus(String type, String status);
}
