package com.axieva.InsuranceClaim.Service;

import com.axieva.InsuranceClaim.Dtos.ClaimDto;
import com.axieva.InsuranceClaim.Entity.Claim;
import com.axieva.InsuranceClaim.Entity.Policy;
import com.axieva.InsuranceClaim.Repositories.ClaimRepo;
import com.axieva.InsuranceClaim.Repositories.PolicyHolderRepo;
import com.axieva.InsuranceClaim.Repositories.PolicyRepo;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class ClaimService {

    private static final Logger logger = LoggerFactory.getLogger(ClaimService.class);


    @Autowired
    ClaimRepo claimRepo;

    @Autowired
    PolicyRepo policyRepo;

    @Autowired
    PolicyHolderRepo policyHolderRepo;

    private final Path root = Paths.get("uploads");

    @Transactional
    public ClaimDto create(ClaimDto d){

        Policy p = policyRepo.findById(d.getPolicyId())
                .orElseThrow(() -> new RuntimeException("Policy missing"));

        Claim c = new Claim();
        c.setClaimNumber(d.getClaimNumber());
        c.setClaimDate(d.getClaimDate());
        c.setAmountClaimed(d.getAmountClaimed());
        c.setStatus(d.getStatus());
        c.setPolicy(p);
        try {
            d.setId(claimRepo.save(c).getId());
            log.info("Claim Created Succesfully with Id : {}",c.getId());
        }
        catch (Exception e){
            log.error("Claim creation failed : {}",e.getMessage());
        }

        return d;
    }

    @Transactional
    public void uploadDoc(Integer claimId, MultipartFile file) throws Exception{
        Files.createDirectories(root);
        String filename = claimId + "_" + file.getOriginalFilename();
        Files.copy(file.getInputStream(), root.resolve(filename),
                StandardCopyOption.REPLACE_EXISTING);
        Claim c = claimRepo.findById(claimId)
                .orElseThrow(() -> new RuntimeException("Claim missing"));
        c.setFilePath(filename);

        try {
            claimRepo.save(c);
            log.info("Document uploaded Succesfully for Id : {}",c.getId());
        }
        catch (Exception e){
            log.error("Document uploaded failed : {}",e.getMessage());
        }


    }

    public ClaimDto find(Integer id){
        Claim c = claimRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Not found"));

        ClaimDto claimDto = new ClaimDto();
        claimDto.setId(c.getId());
        claimDto.setClaimDate(c.getClaimDate());
        claimDto.setAmountClaimed(c.getAmountClaimed());
        claimDto.setStatus(c.getStatus());
        claimDto.setPolicyId(c.getPolicy().getId());
        claimDto.setClaimNumber(c.getClaimNumber());
        claimDto.setFilePath(c.getFilePath());

        return claimDto;

    }

    public List<ClaimDto> all(){
        List<Claim> claims = claimRepo.findAll();
        if(claims.isEmpty()){
            throw new RuntimeException("No claims found.");
        }
        List<ClaimDto> claimDtos = new ArrayList<>();

        for(Claim c : claims){
            ClaimDto claimDto = new ClaimDto();

            claimDto.setId(c.getId());
            claimDto.setClaimDate(c.getClaimDate());
            claimDto.setAmountClaimed(c.getAmountClaimed());
            claimDto.setStatus(c.getStatus());
            claimDto.setPolicyId(c.getPolicy().getId());
            claimDto.setClaimNumber(c.getClaimNumber());
            claimDto.setFilePath(c.getFilePath());

            claimDtos.add(claimDto);
        }
        return claimDtos;
    }

}
