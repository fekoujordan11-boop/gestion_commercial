package com.jas.erp.license.services;

import com.jas.erp.license.dto.TypeLicenseDTO;
import com.jas.erp.license.models.TypeLicense;
import com.jas.erp.license.reposotories.TypeLicenseRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TypeLicenseService {
    private final TypeLicenseRepo typeLicenseRepo;

//
    public List<TypeLicense> AllTypeLicense(){
        return  typeLicenseRepo.findAll();
    }

    public TypeLicense create(TypeLicenseDTO typeLicenseDTO){
            TypeLicense typeLicense = new TypeLicense();
            typeLicense.setAccount_nbr(typeLicenseDTO.getAccount_nbr());
            typeLicense.setLabel(typeLicenseDTO.getLabel());
            typeLicense.setPlateform(typeLicenseDTO.getPlateform());
            typeLicense.setPrice(typeLicenseDTO.getPrice());
            typeLicense.setUnite(typeLicenseDTO.getUnite());
            return typeLicenseRepo.save(typeLicense);
    }

}
