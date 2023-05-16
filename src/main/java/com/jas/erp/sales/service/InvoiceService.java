package com.jas.erp.sales.service;

import com.jas.erp.sales.DTO.InvoiceDTO;
import com.jas.erp.sales.model.Invoice;

import java.util.List;

public interface InvoiceService {

    Invoice SaveInvoice(InvoiceDTO invoiceDTO);
    Invoice EditInvoice(InvoiceDTO invoiceDTO);
    List<Invoice> GetAllInvoice ();
}
