package com.axieva.InsuranceClaim.Dtos;


import lombok.Data;

import java.time.LocalDate;
@Data
public class PolicyHolderDto {
    private Integer id;
    private String name;
    private String email;
    private LocalDate dob;
    private String phone;
}
