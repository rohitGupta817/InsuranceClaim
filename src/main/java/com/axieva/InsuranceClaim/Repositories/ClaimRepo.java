package com.axieva.InsuranceClaim.Repositories;

import com.axieva.InsuranceClaim.Entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepo extends JpaRepository<Claim,Integer> {
}
