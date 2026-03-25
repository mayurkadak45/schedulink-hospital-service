package com.schedulink.hospital.entity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalRequest {

    @Id
    private String requestId; 

    @Email
    private String email;

    @NotBlank
    private String name;

    @NotBlank
    private String address;

    @Pattern(regexp = "\\d{6}")
    private String pincode;

    private String status = "PENDING";

    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "hospitalRequest", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RequestDoctor> doctors;

    
    @PrePersist
    public void generateRequestId() {
        if (this.requestId == null) {
            this.requestId = "REQ-" + UUID.randomUUID().toString();
        }
    }
}