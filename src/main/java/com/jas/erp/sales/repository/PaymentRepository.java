package com.jas.erp.sales.repository;

import com.jas.erp.sales.model.Invoice;
import com.jas.erp.sales.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long> {

    @Query("SELECT p FROM Payment p WHERE p.invoice = :invoice ORDER BY p.payment_date DESC")
    Payment findLastPaymentByInvoice(@Param("invoice") Invoice invoice);

    List<Payment> findAllByInvoice(Invoice invoice);

}
