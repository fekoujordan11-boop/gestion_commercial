package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.DTO.SupplierDTO;
import com.jas.erp.tierce.model.Supplier;

import java.util.List;
import java.util.Optional;

public interface SupplierService {

    Supplier create(SupplierDTO supplierDTO);
    Supplier update(SupplierDTO supplierDTO);
    void delete(long id);
    List<Supplier> list();
    Optional<Supplier> supplierById(long id);
    Supplier updateStatus(SupplierDTO supplierDTO, long id);
}
