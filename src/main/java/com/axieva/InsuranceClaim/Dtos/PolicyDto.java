package com.axieva.InsuranceClaim.Dtos;

import lombok.Data;

import java.time.LocalDate;
@Data
public class PolicyDto {
    private Integer id;
    private String policyNumber;
    private String type;
    private Double coverageAmount;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer policyHolderId;
}
