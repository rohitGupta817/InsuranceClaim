package com.axieva.InsuranceClaim.Service;

import com.axieva.InsuranceClaim.Dtos.PolicyHolderDto;
import com.axieva.InsuranceClaim.Entity.PolicyHolder;
import com.axieva.InsuranceClaim.Repositories.PolicyHolderRepo;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PolicyHolderService {

    private static final Logger logger = LoggerFactory.getLogger(PolicyHolderService.class);


    @Autowired
    private PolicyHolderRepo policyHolderRepo;

    @Transactional
    public PolicyHolderDto create(PolicyHolderDto d){
        PolicyHolder p = new PolicyHolder();
        p.setName(d.getName());
        p.setEmail(d.getEmail());
        p.setDob(d.getDob());
        p.setPhone(d.getPhone());
        try {
            d.setId( policyHolderRepo.save(p).getId());
            log.info("Policy Holder Created Succesfully with Id : {}",p.getId());
        }
        catch (Exception e){
            log.error("Policy Holder Creation Failed : {}",e.getMessage());
        }

        return d;
    }

    public PolicyHolderDto find(Integer id){
        PolicyHolder policyHolder = policyHolderRepo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        PolicyHolderDto policyHolderDto = new PolicyHolderDto();
        policyHolderDto.setId(policyHolder.getId());
        policyHolderDto.setEmail(policyHolder.getEmail());
        policyHolderDto.setDob(policyHolder.getDob());
        policyHolderDto.setName(policyHolder.getName());

        return policyHolderDto;
    }
}
