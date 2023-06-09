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
import com.jas.erp.sales.repository.PaymentRepository;
import com.jas.erp.sales.service.InvoiceService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@AllArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final CommandeRepository commandRepository;
    private final CommandeDetailsRepository commandeDetailsRepository;
    private final PaymentRepository paymentRepository;



    @Override
    @Transactional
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


        List<Payment> payments = new ArrayList<>();

        for (PaymentDTO paymentDTO : invoiceDTO.getPaymentDTOS()) {
            Payment payment = new Payment();
            payment.setPay_amount(paymentDTO.getPay_amount());
            payment.setPaymentMode(paymentDTO.getPaymentMode());
            payment.setPayment_date(paymentDTO.getPayment_date());
            payment.setStatus(Status.COMPLETED);
            payment.setSupplier_account_ref(paymentDTO.getSupplier_account_ref());
            payment.setPayment_state(paymentDTO.getPayment_state());
            invoice.setRemaining_amount(remainingAmount(invoice.getDiscount_amount(),payment.getPay_amount()));
            payment.setPay_VISA(paymentDTO.getPay_VISA());
            payment.setInvoice(invoice);
            paymentRepository.save(payment);
            payments.add(payment); // Ajouter le paiement à la liste payments
        }
        invoice.setPayments(payments);
        invoice = invoiceRepository.save(invoice);
        command.setInvoice(invoice);
        commandRepository.save(command);
        return invoice;
    }



    @Override
    public List<Invoice> GetAllInvoice() {
        return invoiceRepository.findAll();
    }

    @Override
    public Optional<Invoice> getInv(long inv_id) {
        return invoiceRepository.findById(inv_id);
    }

    public double calculateDiscount(double totalAmount , double discount_rate ){
        double discount = (totalAmount*discount_rate)/100;
        return discount;
    }

    @Transactional
    public void addPaymentToInvoice(long invoiceId, PaymentDTO paymentDTO) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(EntityNotFoundException::new);

        List<Payment> payments = invoice.getPayments();
        if (payments == null) {
            payments = new ArrayList<>();
        }

        // Créer une nouvelle instance de Payment à partir du DTO
        Payment payment = new Payment();
        payment.setPay_amount(paymentDTO.getPay_amount());
        payment.setPaymentMode(paymentDTO.getPaymentMode());
        payment.setPayment_date(paymentDTO.getPayment_date());
        payment.setSupplier_account_ref(paymentDTO.getSupplier_account_ref());
        payment.setPay_VISA(paymentDTO.getPay_VISA());
        payment.setStatus(paymentDTO.getStatus());
        payment.setPayment_state(paymentDTO.getPayment_state());
        paymentRepository.save(payment);
        // Associer le paiement à la facture
        payment.setInvoice(invoice);
        payments.add(payment);

        // Mettre à jour le montant restant à payer
        double remainingAmount = invoice.getRemaining_amount() - payment.getPay_amount();
        invoice.setRemaining_amount(remainingAmount);

        // Mettre à jour la facture avec la liste de paiements modifiée
        invoice.setPayments(payments);

        // Enregistrer les modifications dans la base de données
        invoiceRepository.save(invoice);
    }

    @Transactional
    @Override
    public void removePaymentFromInvoice(long invoiceId, long paymentId) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(EntityNotFoundException::new);

        List<Payment> payments = invoice.getPayments();
        if (payments == null || payments.isEmpty()) {
            // La liste de paiements est vide, rien à supprimer
            log.info("La liste de paiements est vide, rien à supprimer");
            return;
        }

        // Rechercher le paiement à supprimer
        Payment paymentToRemove = null;
        for (Payment payment : payments) {
            if (payment.getPay_id() == paymentId) {
                paymentToRemove = payment;
                break;
            }
        }

        if (paymentToRemove == null) {
            // Le paiement n'a pas été trouvé dans la liste
            log.info("Le paiement n'a pas été trouvé dans la liste");
            return;
        }

        // Supprimer le paiement de la liste
        payments.remove(paymentToRemove);

        // Mettre à jour le montant restant à payer
        double remainingAmount = invoice.getRemaining_amount() + paymentToRemove.getPay_amount();
        invoice.setRemaining_amount(remainingAmount);

        // Mettre à jour la facture avec la liste de paiements modifiée
        invoice.setPayments(payments);

        // Enregistrer les modifications dans la base de données
        invoiceRepository.save(invoice);
    }


    public double remainingAmount(double discount_amount , double pay_amount){
        double remaining = discount_amount-pay_amount;
        return remaining;
    }


}
