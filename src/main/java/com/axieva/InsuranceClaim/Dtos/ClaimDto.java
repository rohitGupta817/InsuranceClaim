package com.axieva.InsuranceClaim.Dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ClaimDto {
    private Integer id;
    private String claimNumber;
    private LocalDate claimDate;
    private Double amountClaimed;
    private String status;
    private String filePath;
    private Integer policyId;

}
