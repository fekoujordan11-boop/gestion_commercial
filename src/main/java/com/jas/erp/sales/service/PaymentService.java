package com.jas.erp.sales.service;
import com.jas.erp.sales.DTO.PaymentDTO;
import com.jas.erp.sales.model.Payment;

import java.util.List;

public interface PaymentService {

   Payment createPayment(PaymentDTO paymentDTO);
   Payment UpdatePayment(PaymentDTO paymentDTO);
   List<Payment> getAllPayment();
   void  deletePayment(Long id);
   Payment assignPayment(Long invoiceId,Long paymentId);
   Payment paymentConfirmed(Long pay_id);
   Payment cancelPayment(Long pay_id);
}
