package com.jas.erp.sales.service;

import com.jas.erp.sales.DTO.InvoiceDTO;
import com.jas.erp.sales.model.Invoice;

import java.util.List;

public interface InvoiceService {

    Invoice GenerateInvoice(InvoiceDTO invoiceDTO , int commandId,int cmDetailsId);
    Invoice EditInvoice(InvoiceDTO invoiceDTO);
    List<Invoice> GetAllInvoice ();
}
