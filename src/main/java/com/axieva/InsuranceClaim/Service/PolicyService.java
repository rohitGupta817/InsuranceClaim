package com.axieva.InsuranceClaim.Service;

import com.axieva.InsuranceClaim.Dtos.PolicyDto;
import com.axieva.InsuranceClaim.Entity.Policy;
import com.axieva.InsuranceClaim.Entity.PolicyHolder;
import com.axieva.InsuranceClaim.Repositories.PolicyHolderRepo;
import com.axieva.InsuranceClaim.Repositories.PolicyRepo;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PolicyService {

    private static final Logger logger = LoggerFactory.getLogger(PolicyService.class);


    @Autowired
    PolicyHolderRepo policyHolderRepo;

    @Autowired
    PolicyRepo policyRepo;

    @Transactional
    public PolicyDto create(PolicyDto d){
        PolicyHolder h = policyHolderRepo.findById(d.getPolicyHolderId())
                .orElseThrow(() -> new RuntimeException("Holder missing"));
        Policy p = new Policy();
        p.setPolicyNumber(d.getPolicyNumber());
        p.setType(d.getType());
        p.setCoverageAmount(d.getCoverageAmount());
        p.setStartDate(d.getStartDate());
        p.setEndDate(d.getEndDate());
        p.setPolicyHolder(h);
        try {
            d.setId(policyRepo.save(p).getId());
            log.info("Policy Created Succesfully with Id : {}",p.getId());
        }
        catch (Exception e){
            log.error("Policy Creation Failed : {}",e.getMessage());
        }

        return d;
    }

    public PolicyDto find(Integer id){
        Policy policy = policyRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Not found"));

        PolicyDto policyDto = new PolicyDto();
        policyDto.setId(policy.getId());
        policyDto.setPolicyNumber(policy.getPolicyNumber());
        policyDto.setStartDate(policy.getStartDate());
        policyDto.setEndDate(policy.getEndDate());
        policyDto.setType(policy.getType());
        policyDto.setCoverageAmount(policy.getCoverageAmount());
        policyDto.setPolicyHolderId(policy.getPolicyHolder().getId());

        return policyDto;

    }

}
