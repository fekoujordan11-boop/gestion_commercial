package com.jas.erp.sales.repository;

import com.jas.erp.sales.model.BillPay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillPayRepository extends JpaRepository<BillPay,Long> {
}
