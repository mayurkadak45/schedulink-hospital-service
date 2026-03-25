package com.schedulink.hospital.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class HospitalRequestResponseDto {

    private String requestId;
    private String email;
    private String name;
    private String address;
    private String pincode;
    private String status;
    private LocalDateTime createdAt;

    private List<RequestDoctorResponseDto> doctors;
}