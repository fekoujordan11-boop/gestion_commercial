package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepo extends JpaRepository<Supplier,Long> {
}
