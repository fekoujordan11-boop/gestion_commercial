package com.jas.erp.license.services;

import com.jas.erp.license.models.LicenseClose;
import com.jas.erp.license.reposotories.LicenceCloseRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class LicenseCloseService {
//
    private final LicenceCloseRepo licenceCloseRepo;

    public List<LicenseClose> AllLicenClose(){
        return licenceCloseRepo.findAll();
    }
}
