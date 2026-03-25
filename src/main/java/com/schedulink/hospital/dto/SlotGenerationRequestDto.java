package com.schedulink.hospital.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;

@Data
public class SlotGenerationRequestDto {

    private LocalDate date;
    private Long doctorId;

    private LocalTime startTime;
    private LocalTime endTime;

    private int numberOfSlots;
    private int breakMinutes;
    
    private Double price;

    private String type;
}