package com.axieva.InsuranceClaim.service;

import com.axieva.InsuranceClaim.Dtos.ClaimDto;
import com.axieva.InsuranceClaim.Entity.Claim;
import com.axieva.InsuranceClaim.Entity.Policy;
import com.axieva.InsuranceClaim.Entity.PolicyHolder;
import com.axieva.InsuranceClaim.Repositories.ClaimRepo;
import com.axieva.InsuranceClaim.Repositories.PolicyHolderRepo;
import com.axieva.InsuranceClaim.Repositories.PolicyRepo;
import com.axieva.InsuranceClaim.Service.ClaimService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.mock.web.MockMultipartFile;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class ClaimServiceTest {

    @Mock ClaimRepo claimRepo;
    @Mock PolicyRepo policyRepo;
    @Mock PolicyHolderRepo policyHolderRepo;
    @InjectMocks
    ClaimService service;

    @BeforeEach
    void init() { MockitoAnnotations.openMocks(this); }

    // ---------- create ----------
    @Test
    void create_validInput_returnsDto() {
        ClaimDto dto = new ClaimDto();
        dto.setClaimNumber("CLM001");
        dto.setClaimDate(LocalDate.now());
        dto.setAmountClaimed(Double.valueOf(8_000));
        dto.setStatus("OPEN");
        dto.setPolicyId(11);

        when(policyRepo.findById(11)).thenReturn(Optional.of(new Policy()));
        when(policyHolderRepo.findById(22)).thenReturn(Optional.of(new PolicyHolder()));
        Claim persisted = new Claim(); persisted.setId(3);
        when(claimRepo.save(any(Claim.class))).thenReturn(persisted);

        ClaimDto out = service.create(dto);

        assertEquals(3, out.getId());
        verify(claimRepo).save(any(Claim.class));
    }

    // ---------- upload ----------
    @Test
    void uploadDoc_storesFileAndUpdatesEntity() throws Exception {
        Claim existing = new Claim(); existing.setId(5);
        when(claimRepo.findById(5)).thenReturn(Optional.of(existing));
        when(claimRepo.save(any())).thenAnswer(i -> i.getArgument(0));

        MockMultipartFile file =
                new MockMultipartFile("file", "doc.pdf", "application/pdf", "dummy".getBytes());

        service.uploadDoc(5, file);

        verify(claimRepo).save(argThat(c -> c.getFilePath().startsWith("5_")));
    }

    // ---------- find ----------
    @Test
    void find_existingId_returnsDto() {

        Policy policy = new Policy();
        policy.setId(55);

        Claim claim = new Claim();
        claim.setId(1);
        claim.setClaimNumber("CLM001");
        claim.setPolicy(policy);
        when(claimRepo.findById(1)).thenReturn(Optional.of(claim));


        ClaimDto dto = service.find(1);

        assertEquals("CLM001", dto.getClaimNumber());
    }

    @Test
    void find_unknownId_throws() {
        when(claimRepo.findById(404)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.find(404));
    }

    // ---------- all ----------
    @Test
    void all_nonEmpty_returnsList() {
        Claim c = new Claim(); c.setId(1);
        Policy policy = new Policy();
        policy.setId(55);
        c.setPolicy(policy);
        when(claimRepo.findAll()).thenReturn(List.of(c));

        List<ClaimDto> list = service.all();

        assertEquals(1, list.size());
    }

    @Test
    void all_empty_throws() {
        when(claimRepo.findAll()).thenReturn(Collections.emptyList());
        assertThrows(RuntimeException.class, () -> service.all());
    }
}
