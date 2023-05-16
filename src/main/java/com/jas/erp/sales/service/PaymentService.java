package com.jas.erp.sales.service;

import com.jas.erp.sales.DTO.InvoiceDTO;
import com.jas.erp.sales.DTO.PaymentDTO;
import com.jas.erp.sales.model.Invoice;
import com.jas.erp.sales.model.Payment;

import java.util.List;

public interface PaymentService {

   Payment createPayment(PaymentDTO paymentDTO);
   List<Payment> getAllPayment();
}
