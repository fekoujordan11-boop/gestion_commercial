package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.DTO.SupplierDTO;
import com.jas.erp.tierce.model.Supplier;

public interface SupplierService {

    Supplier create(SupplierDTO supplierDTO, MoralPersonDTO moralPersonDTO);
    Supplier update(SupplierDTO supplierDTO,MoralPersonDTO moralPersonDTO);
}
