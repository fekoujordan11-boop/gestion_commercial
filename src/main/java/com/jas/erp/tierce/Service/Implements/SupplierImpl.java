package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.SupplierDTO;

import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.Repository.SupplierRepo;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.Service.SupplierService;
import com.jas.erp.tierce.model.MoralPerson;
import com.jas.erp.tierce.model.Supplier;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;

import static com.jas.erp.tierce.Enums.DefaultPerson.MORALE;


@Service
@AllArgsConstructor
public class SupplierImpl implements SupplierService {

    private final MoralPersonService mpService;
    private final SupplierRepo supplierRepo;

    @Override
    public Supplier create(SupplierDTO supplierDTO) {
        Supplier supplier = new Supplier();
        supplier.setIsDefault(supplierDTO.getIsDefault());
        supplier.setStatus(Statuts.ACTIVE);
        getDefaultPerson(supplierDTO,supplier);
        return supplierRepo.save(supplier);
    }

    private void getDefaultPerson(SupplierDTO supplierDTO, Supplier supplier){
        if (supplierDTO.getIsDefault() == MORALE) {
            MoralPerson moralPerson = mpService.create(supplierDTO.getMoralPerson());
            supplier.setMoralPerson(moralPerson);
        }
    }

    @Override
    public Supplier update(SupplierDTO supplierDTO) {
        Supplier sp = new Supplier();
        sp.setId(supplierDTO.getId());
        sp.setIsDefault(supplierDTO.getIsDefault());
//        MoralPerson mp = mpService.update(supplierDTO.getMoral_person());
//        sp.setMoral_person(mp);
        return supplierRepo.save(sp);
    }

    @Override
    public void delete(long id) {supplierRepo.deleteById(id);}

    @Override
    public List<Supplier> list() {return supplierRepo.findAll();}

    @Override
    public Optional<Supplier> supplierById(long id) {return supplierRepo.findById(id);}

    @Override
    public Supplier updateStatus(SupplierDTO supplierDTO, long id) {
        Supplier sup = supplierRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        sup.setStatus(supplierDTO.getStatus());
        return supplierRepo.save(sup);
    }
}
