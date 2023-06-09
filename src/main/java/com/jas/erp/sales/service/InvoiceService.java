package com.jas.erp.sales.service;

import com.jas.erp.sales.DTO.InvoiceDTO;
import com.jas.erp.sales.DTO.PaymentDTO;
import com.jas.erp.sales.model.Invoice;

import java.util.List;
import java.util.Optional;

public interface InvoiceService {

    Invoice GenerateInvoice(InvoiceDTO invoiceDTO , int commandId,int cmDetailsId);
    void addPaymentToInvoice(long inv_id, PaymentDTO paymentDTO);
    List<Invoice> GetAllInvoice ();
    Optional<Invoice> getInv(long inv_id);
    void removePaymentFromInvoice(long invoiceId, long paymentId);

}
