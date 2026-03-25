package com.schedulink.hospital.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "hospitals")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hospital {

    @Id
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    @Column(nullable = false, unique = true)
    private String email;  

    
    @Column(unique = true, nullable = false, updatable = false)
    private String hospitalId;

    @NotBlank(message = "Hospital name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Pincode is required")
    private String pincode;

    @NotBlank(message = "Password is required")
    private String password;
    
    @Builder.Default
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "hospital_email")
    private List<Doctor> doctors=new ArrayList<>();
    
    
    @Builder.Default
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
        name = "hospital_reviews",
        joinColumns = @JoinColumn(name = "hospital_email")
    )
    private List<Review> reviews=new ArrayList<>();
    
    @Builder.Default
    private Integer totalRating = 0;

    @Builder.Default
    private Integer totalReviews = 0;

    @Builder.Default
    @Column
    private Double rating = 0.0;
    

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    
    @PrePersist
    public void generateHospitalId() {
        if (this.hospitalId == null) {
            this.hospitalId = "HOS-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
    }
}