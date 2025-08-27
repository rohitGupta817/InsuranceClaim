package com.axieva.InsuranceClaim.Repositories;

import com.axieva.InsuranceClaim.Entity.PolicyHolder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyHolderRepo extends JpaRepository<PolicyHolder,Integer> {
}
