package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.DTO.SupplierDTO;
import com.jas.erp.tierce.Repository.MoralPersonRepo;
import com.jas.erp.tierce.Repository.SupplierRepo;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.Service.SupplierService;
import com.jas.erp.tierce.model.MoralPerson;
import com.jas.erp.tierce.model.Supplier;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityExistsException;

@Service
@AllArgsConstructor
public class SupplierImpl implements SupplierService {

    private final MoralPersonService mpservice;
    private final SupplierRepo supplierRepo;

    @Override
    public Supplier create(SupplierDTO supplierDTO, MoralPersonDTO moralPersonDTO) {

        Supplier sp = new Supplier();
        sp.setIsdefault(supplierDTO.getIsdefault());
        sp.setStatut(supplierDTO.getStatuts());
        MoralPerson mp = mpservice.create(moralPersonDTO);
        sp.setMoral_person(mp);
        return supplierRepo.save(sp);
    }

    @Override
    public Supplier update(SupplierDTO supplierDTO,MoralPersonDTO moralPersonDTO) {

        Supplier sp = new Supplier();
        sp.setId(moralPersonDTO.getId());
        sp.setIsdefault(supplierDTO.getIsdefault());
        sp.setStatut(supplierDTO.getStatuts());
        MoralPerson mp = mpservice.update(moralPersonDTO);
        sp.setMoral_person(mp);
        return supplierRepo.save(sp);
    }
}
