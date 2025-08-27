package com.axieva.InsuranceClaim.Repositories;

import com.axieva.InsuranceClaim.Entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepo extends JpaRepository<Policy,Integer> {

}
