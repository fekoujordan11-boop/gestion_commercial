package com.jas.erp.license.services;

import com.jas.erp.license.models.LicenseUse;
import com.jas.erp.license.reposotories.LicenseUseRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class LicenseUseService {
    //

    private final LicenseUseRepo licenseUseRepo;
    public List<LicenseUse> AllLicenseUse(){
        return licenseUseRepo.findAll();
    }
}
