package com.axieva.InsuranceClaim.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "claims")
@Data
public class Claim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String claimNumber;
    private LocalDate claimDate;
    private Double amountClaimed;
    private String status;
    private String filePath;

    @ManyToOne
    @JoinColumn(name = "policy_id")
    private Policy policy;

}