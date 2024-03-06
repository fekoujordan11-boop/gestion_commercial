package com.jas.erp.license.services;

import com.jas.erp.license.enums.Statut;
import com.jas.erp.license.models.License;
import com.jas.erp.license.reposotories.LicenseRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class LicenseService {
    private final LicenseRepo licenseRepo;



    public List<License> AllLicense(){return licenseRepo.findAll();}

    public License create(long companyID,long typeLicenceID){
        License license = new License();
        license.setCompany_id(companyID);
        license.setType_licnese_id(typeLicenceID);
        license.setStatut(Statut.ACTIVATED);
        license.setKey(UUID.randomUUID().toString().toUpperCase());
        return licenseRepo.save(license);
    }
//
    public Boolean checkLicenseCompany(Long companyID){
        License license = licenseRepo.findLicenseActiveCompany(companyID);
        if(license!= null){
            return true;
        }else {
            return false;
        }
    }

}
