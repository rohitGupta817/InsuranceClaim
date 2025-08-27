package com.axieva.InsuranceClaim.Controllers;

import com.axieva.InsuranceClaim.Dtos.PolicyHolderDto;
import com.axieva.InsuranceClaim.Service.PolicyHolderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.RolesAllowed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/policyholders")
@Tag(name = "PolicyHolder", description = "PolicyHolder management APIs")
@RolesAllowed(value = "ADMIN")
public class PolicyHolderController {
    private static final Logger logger = LoggerFactory.getLogger(PolicyHolderController.class);

    @Autowired
    PolicyHolderService policyHolderService;

    @PostMapping
    @Operation(summary = "Create a new PolicyHolder")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createPolicyHolder(@RequestBody PolicyHolderDto request) {
        try {
            return ResponseEntity.ok(policyHolderService.create(request));
        } catch (Exception e) {
            logger.error("Error creating PolicyHolder: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Failed to create PolicyHolder: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get PolicyHolder by ID")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getPolicyHolder(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(policyHolderService.find(id));
        } catch (Exception e) {
            logger.error("Error fetching PolicyHolder: {}", e.getMessage());
               return ResponseEntity.badRequest().body("PolicyHolder not found");
        }
    }

}
