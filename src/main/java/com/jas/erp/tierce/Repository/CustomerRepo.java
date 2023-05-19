package com.jas.erp.tierce.Repository;

import com.jas.erp.tierce.model.Contract;
import com.jas.erp.tierce.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepo extends JpaRepository<Customer,Long> {
}
