package com.axieva.InsuranceClaim.Controllers;

import com.axieva.InsuranceClaim.Dtos.PolicyDto;
import com.axieva.InsuranceClaim.Service.PolicyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/policies")
@Tag(name = "Policy", description = "Policy management APIs")
public class PolicyController {

    private static final Logger logger = LoggerFactory.getLogger(PolicyController.class);

    @Autowired
    PolicyService policyService;

    @PostMapping
    @Operation(summary = "Create a new Policy")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createPolicy(@RequestBody PolicyDto request) {
        try {
            return ResponseEntity.ok(policyService.create(request));
        } catch (Exception e) {
            logger.error("Error creating Policy: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Failed to create Policy: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Policy by ID")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<?> getPolicy(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(policyService.find(id));
        } catch (Exception e) {
            logger.error("Error fetching Policy: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Policy not found");
        }
    }
}