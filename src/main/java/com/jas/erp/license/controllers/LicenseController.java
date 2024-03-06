package com.jas.erp.license.controllers;

import com.jas.erp.license.dto.TypeLicenseDTO;
import com.jas.erp.license.models.License;
import com.jas.erp.license.models.LicenseClose;
import com.jas.erp.license.models.LicenseUse;
import com.jas.erp.license.models.TypeLicense;
import com.jas.erp.license.services.LicenseCloseService;
import com.jas.erp.license.services.LicenseService;
import com.jas.erp.license.services.LicenseUseService;
import com.jas.erp.license.services.TypeLicenseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/kyria")
public class LicenseController {
    //licence controller
    private final LicenseService licenseService;
    private final LicenseCloseService licenseCloseService;
    private final LicenseUseService licenseUseService;
    private final TypeLicenseService typeLicenseService;


    @GetMapping("/license/all")
    public List<License> AllLicense(){
        log.info("getting all license...");
        return licenseService.AllLicense();
    }
    @GetMapping("/license/close/all")
    public List<LicenseClose> AllLicenseClose(){
        log.info("getting all license close...");
        return licenseCloseService.AllLicenClose();
    }
    @GetMapping("/license/use/all")
    public List<LicenseUse> AllLicenseUse(){
        log.info("getting all license use...");
        return licenseUseService.AllLicenseUse();
    }
    @GetMapping("/license/type/all")
    public List<TypeLicense> AllLicenseType(){
        log.info("getting all license type...");
        return typeLicenseService.AllTypeLicense();
    }
    @PostMapping("/license/type/new")
    public TypeLicense createTypeLicense(@RequestBody TypeLicenseDTO typeLicenseDTO){
        log.info("create type license...");
        return typeLicenseService.create(typeLicenseDTO);
    }

    @PostMapping("/license/new/{companyID}/{typeLicenceID}")
    public License createLicense(@PathVariable long companyID, @PathVariable long typeLicenceID){
        log.info("create license for company...");
        return licenseService.create(companyID,typeLicenceID);
    }

    @GetMapping("/license/check/company/{companyID}")
    public Boolean checkCompany(@PathVariable Long companyID){
        log.info("check company...");
        return licenseService.checkLicenseCompany(companyID);
    }



}
