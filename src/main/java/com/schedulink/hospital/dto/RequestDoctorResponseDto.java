package com.schedulink.hospital.dto;

import java.util.List;

import lombok.Data;

@Data
public class RequestDoctorResponseDto {

    private String name;
    private String speciality;
    private List<String> qualifications;
}