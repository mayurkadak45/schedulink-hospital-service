package com.schedulink.hospital.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmergencySlotDto {
	private Long slotId;   

    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime startTime;

    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime endTime;
    
    private LocalDate date;
    
    private String hospitalName;
    
    private String doctorName;
    
    private String speciality;
    
    private String address;

    private String status;

    private String type;
    
    private Double price;
}
