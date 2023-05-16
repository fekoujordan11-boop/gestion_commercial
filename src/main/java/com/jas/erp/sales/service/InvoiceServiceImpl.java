package com.jas.erp.sales.service;

import com.jas.erp.sales.DTO.InvoiceDTO;
import com.jas.erp.sales.model.Invoice;
import com.jas.erp.sales.repository.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceServiceImpl implements InvoiceService{

    private final InvoiceRepository invoiceRepository;

    public InvoiceServiceImpl(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    public Invoice SaveInvoice(InvoiceDTO invoiceDTO) {
        return null;
    }

    @Override
    public Invoice EditInvoice(InvoiceDTO invoiceDTO) {
        return null;
    }

    @Override
    public List<Invoice> GetAllInvoice() {
        return null;
    }
}
