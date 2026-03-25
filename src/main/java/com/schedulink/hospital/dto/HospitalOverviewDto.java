package com.schedulink.hospital.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalOverviewDto {

    private String email;
    private String name;
    private String address;
    private Double rating;
}