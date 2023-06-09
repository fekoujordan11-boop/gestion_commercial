package com.jas.erp.sales.service.implement;

import com.jas.erp.commande.Models.Commande;
import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.commande.Repository.CommandeDetailsRepository;
import com.jas.erp.commande.Repository.CommandeRepository;
import com.jas.erp.sales.DTO.InvoiceDTO;
import com.jas.erp.sales.DTO.PaymentDTO;
import com.jas.erp.sales.Enums.Status;
import com.jas.erp.sales.model.Invoice;
import com.jas.erp.sales.model.Payment;
import com.jas.erp.sales.repository.InvoiceRepository;
import com.jas.erp.sales.service.InvoiceService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.ArrayList;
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
        invoice.setDiscount_rate(invoiceDTO.getDiscount_rate());
        invoice.setDiscount_amount(calculateDiscount(command.getOrd_PreTAxAmount(),invoice.getDiscount_rate()));
        invoice.setPaymentDeadLine(invoiceDTO.getPaymentDeadLine());
        invoice.setRegisteredDate(invoiceDTO.getRegisteredDate());
        invoice.setTotal_amount(command.getOrd_PreTAxAmount());
        invoice.setTotal_amount_letter(command.getOrd_TotalAmountLetter());
        invoice.setValueAddedTax(commandeDetails.getOod_valueAddTAxe());
        invoice = invoiceRepository.save(invoice);

        List<Payment> payments = new ArrayList<>();

        for (Payment payment:invoice.getPayments()){
          payment.setPaymentMode(payment.getPaymentMode());
          payment.setPayment_date(payment.getPayment_date());
          payment.setStatus(Status.COMPLETED);
          payment.setPay_amount(payment.getPay_amount());
          payment.setSupplier_account_ref(payment.getSupplier_account_ref());
          payment.setPayment_state(payment.getPayment_state());
          payment.setPay_VISA(payment.getPay_VISA());
          payment.setInvoice(invoice);
          payments.add(payment);

        }

        invoice.setPayments(payments);
        command.setInvoice(invoice);
        commandRepository.save(command);
        return invoice;
    }



    @Override
    public List<Invoice> GetAllInvoice() {
        return invoiceRepository.findAll();
    }

    public double calculateDiscount(double totalAmount , double discount_rate ){
        double discount = (totalAmount*discount_rate)/100;
        return discount;
    }


}
