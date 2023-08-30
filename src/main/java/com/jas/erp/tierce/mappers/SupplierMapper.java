package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.SupplierDTO;
import com.jas.erp.tierce.model.Supplier;


public interface SupplierMapper {
    Supplier mapToSupplierDTO(SupplierDTO supplierDTO);
    SupplierDTO mapToSupplier(Supplier supplier);
}
