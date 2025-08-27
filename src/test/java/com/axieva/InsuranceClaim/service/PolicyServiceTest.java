package com.axieva.InsuranceClaim.service;


import com.axieva.InsuranceClaim.Dtos.PolicyDto;
import com.axieva.InsuranceClaim.Entity.Policy;
import com.axieva.InsuranceClaim.Entity.PolicyHolder;
import com.axieva.InsuranceClaim.Repositories.PolicyHolderRepo;
import com.axieva.InsuranceClaim.Repositories.PolicyRepo;
import com.axieva.InsuranceClaim.Service.PolicyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PolicyServiceTest {

        @Mock PolicyRepo policyRepo;
        @Mock PolicyHolderRepo policyHolderRepo;
        @InjectMocks
        PolicyService service;

        @BeforeEach
        void init() { MockitoAnnotations.openMocks(this); }

        @Test
        void create_validInput_savesAndReturnsDto() {
            PolicyDto dto = new PolicyDto();
            dto.setPolicyNumber("POL123");
            dto.setType("Health");
            dto.setCoverageAmount(Double.valueOf(50_000));
            dto.setStartDate(LocalDate.of(2025,1,1));
            dto.setEndDate(LocalDate.of(2030,1,1));
            dto.setPolicyHolderId(1);

            when(policyHolderRepo.findById(1)).thenReturn(Optional.of(new PolicyHolder()));
            Policy saved = new Policy(); saved.setId(10);
            when(policyRepo.save(any(Policy.class))).thenReturn(saved);

            PolicyDto out = service.create(dto);

            assertEquals(10, out.getId());
            verify(policyRepo).save(any(Policy.class));
        }

        @Test
        void find_existingId_returnsDto() {
            PolicyHolder po = new PolicyHolder();
            po.setId(1);
            Policy p = new Policy(); p.setId(5); p.setPolicyNumber("POLX"); p.setPolicyHolder(po);
            when(policyRepo.findById(5)).thenReturn(Optional.of(p));

            PolicyDto dto = service.find(5);

            assertEquals("POLX", dto.getPolicyNumber());
        }

        @Test
        void find_unknownId_throws() {
            when(policyRepo.findById(77)).thenReturn(Optional.empty());
            assertThrows(RuntimeException.class, () -> service.find(77));
        }


}
