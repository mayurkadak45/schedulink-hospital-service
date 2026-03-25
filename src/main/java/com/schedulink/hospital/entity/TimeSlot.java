package com.schedulink.hospital.entity;

import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimeSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long slotId;

    private LocalTime startTime;

    private LocalTime endTime;

    private String status;

    private String type;
    
    private String userName;

    private String userEmail;
    
    @Column(unique = true)
    private String bookingId;
    
    private Double price;

   
    @ManyToOne
    @JoinColumn(name = "schedule_id")
    private Schedule schedule;
}