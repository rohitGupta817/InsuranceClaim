package com.axieva.InsuranceClaim.Controllers;


import com.axieva.InsuranceClaim.Dtos.ClaimDto;
import com.axieva.InsuranceClaim.Service.ClaimService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


@RestController
@RequestMapping("/api/claims")
@Tag(name = "Claim", description = "Claim management APIs")
public class ClaimController {

    private static final Logger logger = LoggerFactory.getLogger(ClaimController.class);

    @Autowired
    ClaimService claimService;

    @PostMapping
    @Operation(summary = "Create a new Claim")
    @PreAuthorize("hasRole('AGENT')")
    public ResponseEntity<?> createClaim(@RequestBody ClaimDto request) {
        try {
            return ResponseEntity.ok(claimService.create(request));
        } catch (Exception e) {
            logger.error("Error creating Claim: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Failed to create Claim: " + e.getMessage());
        }
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(
            summary = "Upload document for a claim",
            description = "Uploads a single file along with a claim ID."
    )
    @PreAuthorize("hasRole('AGENT')")
    public ResponseEntity<?> uploadClaimDocument(@RequestParam("claimId") Integer claimId,
                                                 @RequestParam("file") MultipartFile file) {
        try {
            claimService.uploadDoc(claimId,file);
            return ResponseEntity.ok("File uploaded successfully: " + file.getName());
         } catch (IOException e) {
            logger.error("Error uploading file: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Failed to upload file: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error uploading file: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Claim not found");
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Claim details by ID")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<?> getClaim(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(claimService.find(id));
        } catch (Exception e) {
            logger.error("Error fetching Claim: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Claim not found");
        }
    }

    @GetMapping("/all")
    @Operation(summary = "Get all Claims")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ClaimDto>> getAllClaims() {
        try {
            List<ClaimDto> claims= claimService.all();
            logger.info("Retrieved {} claims", claims.size());
            return ResponseEntity.ok(claims);
        } catch (Exception e) {
            logger.error("Error fetching all claims: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
}