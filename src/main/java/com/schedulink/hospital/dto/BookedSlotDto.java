package com.schedulink.hospital.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookedSlotDto {

	private LocalDate date;
	
    private LocalTime startTime;

    private LocalTime endTime;

    private String status;

    private String type;

    private String userName;

    private String userEmail;

    private String bookingId;
    
    private Double price;
}