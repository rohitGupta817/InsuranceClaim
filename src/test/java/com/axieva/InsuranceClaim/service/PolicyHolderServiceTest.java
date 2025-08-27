package com.axieva.InsuranceClaim.service;

import com.axieva.InsuranceClaim.Dtos.PolicyHolderDto;
import com.axieva.InsuranceClaim.Entity.PolicyHolder;
import com.axieva.InsuranceClaim.Repositories.PolicyHolderRepo;
import com.axieva.InsuranceClaim.Service.PolicyHolderService;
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


class PolicyHolderServiceTest {

    @Mock
    private PolicyHolderRepo policyHolderRepo;

    @InjectMocks
    private PolicyHolderService service;

    @BeforeEach
    void init() { MockitoAnnotations.openMocks(this); }

    @Test
    void create_shouldPersistAndReturnDto() {
        PolicyHolderDto dto = new PolicyHolderDto();
        dto.setName("John");
        dto.setEmail("john@example.com");
        dto.setDob(LocalDate.of(1990,1,1));
        dto.setPhone("9999999999");

        PolicyHolder saved = new PolicyHolder();
        saved.setId(1);
        when(policyHolderRepo.save(any(PolicyHolder.class))).thenReturn(saved);

        PolicyHolderDto result = service.create(dto);

        assertEquals(1, result.getId());
        verify(policyHolderRepo, times(1)).save(any(PolicyHolder.class));
    }

    @Test
    void find_existingId_returnsDto() {
        PolicyHolder entity = new PolicyHolder();
        entity.setId(2);
        entity.setName("Alice");
        when(policyHolderRepo.findById(2)).thenReturn(Optional.of(entity));

        PolicyHolderDto dto = service.find(2);

        assertEquals("Alice", dto.getName());
    }

    @Test
    void find_unknownId_throws() {
        when(policyHolderRepo.findById(99)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.find(99));
    }
}
