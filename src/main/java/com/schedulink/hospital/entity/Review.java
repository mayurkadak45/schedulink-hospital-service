package com.schedulink.hospital.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    private int rating;          
    private String comment;      
    private String username;     
    private String email; 
    private LocalDateTime createdAt=LocalDateTime.now();
}