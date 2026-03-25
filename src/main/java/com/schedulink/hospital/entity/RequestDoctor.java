package com.schedulink.hospital.entity;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "request_doctor")
public class RequestDoctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  
    @Column(name = "request_doctor_id")                  
    private Long requestDoctorId;

    @NotBlank
    @Column(name = "name")
    private String name;
    
    private String speciality;

    @ElementCollection
    @CollectionTable(
        name = "request_doctor_qualifications",
        joinColumns = @JoinColumn(name = "request_doctor_id", referencedColumnName = "request_doctor_id") 
    )
    @Column(name = "qualification")                      
    private List<String> qualifications;

    @ManyToOne
    @JoinColumn(name = "request_id", nullable = false)
    private HospitalRequest hospitalRequest;
}