package com.jas.erp.sales.service.implement;

import com.jas.erp.commande.Models.Commande;
import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.commande.Repository.CommandeDetailsRepository;
import com.jas.erp.commande.Repository.CommandeRepository;
import com.jas.erp.sales.DTO.InvoiceDTO;
import com.jas.erp.sales.model.Invoice;
import com.jas.erp.sales.repository.InvoiceRepository;
import com.jas.erp.sales.service.InvoiceService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;

@Service
@AllArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final CommandeRepository commandRepository;
    private final CommandeDetailsRepository commandeDetailsRepository;



    @Override
    public Invoice GenerateInvoice(InvoiceDTO invoiceDTO, int commandId,int cmDetailsId) {
        Commande command = commandRepository.findById(commandId).orElseThrow(EntityNotFoundException::new);
        CommandeDetails commandeDetails = commandeDetailsRepository.findById(cmDetailsId).orElseThrow(EntityNotFoundException::new);

        Invoice invoice = new Invoice();
        invoice.setValidation_Date(invoiceDTO.getValidation_Date());
        invoice.setPaymentDeadLine(invoiceDTO.getPaymentDeadLine());
        invoice.setTotal_amount(command.getOrd_PreTAxAmount());
        invoice.setTotal_amount_letter(command.getOrd_TotalAmountLetter());
        invoice.setValueAddedTax(commandeDetails.getOod_valueAddTAxe());
        invoice = invoiceRepository.save(invoice);

        command.setInvoice(invoice);
        commandRepository.save(command);
        return invoice;
    }

    @Override
    public Invoice EditInvoice(InvoiceDTO invoiceDTO) {
        return null;
    }


    @Override
    public List<Invoice> GetAllInvoice() {
        return invoiceRepository.findAll();
    }
}
