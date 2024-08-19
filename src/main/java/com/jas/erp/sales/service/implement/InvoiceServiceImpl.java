package com.jas.erp.sales.service.implement;

import com.jas.erp.commande.Models.Commande;
import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.commande.Repository.CommandeDetailsRepository;
import com.jas.erp.commande.Repository.CommandeRepository;
import com.jas.erp.commande.Service.CommandeService;
import com.jas.erp.commande.utils.ConvertNumber;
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
    private final CommandeService commandeService;

    private final ConvertNumber convertNumber;

    @Override
    @Transactional
    public Invoice GenerateInvoice(InvoiceDTO invoiceDTO, int commandId,int cmDetailsId) {
        Commande command = commandRepository.findById(commandId).orElseThrow(EntityNotFoundException::new);
        CommandeDetails commandeDetails = commandeDetailsRepository.findById(cmDetailsId).orElseThrow(EntityNotFoundException::new);

        Invoice invoice = new Invoice();
        invoice.setValidation_Date(invoiceDTO.getValidation_Date());
        invoice.setPaymentDeadLine(invoiceDTO.getPaymentDeadLine());
        invoice.setTotal_amount(command.getPreTAxAmount());
        invoice.setTotal_amount_letter(command.getTotalAmountLetter());
        invoice.setDiscount_rate(invoiceDTO.getDiscount_rate());
        invoice.setValueAddedTax(commandeDetails.getValueAddTAxe());
        invoice.setDiscount_amount(calculateDiscount(command.getPreTAxAmount(),invoice.getDiscount_rate()));
        invoice.setPaymentDeadLine(invoiceDTO.getPaymentDeadLine());
        invoice.setRegisteredDate(invoiceDTO.getRegisteredDate());
        invoice.setTotal_amount(command.getPreTAxAmount());
        invoice.setTotal_amount_letter(command.getTotalAmountLetter());

//        List<Payment> payments = new ArrayList<>();
//
//        for (PaymentDTO paymentDTO : invoiceDTO.getPaymentDTOS()) {
//            Payment payment = new Payment();
//            payment.setPay_amount(paymentDTO.getPay_amount());
//            payment.setPay_amount_letter(commandeService.convert(paymentDTO.getPay_amount()));
//            payment.setPaymentMode(paymentDTO.getPaymentMode());
//            payment.setPayment_date(paymentDTO.getPayment_date());
//            payment.setStatus(Status.COMPLETED);
//            payment.setSupplier_account_ref(paymentDTO.getSupplier_account_ref());
//            payment.setPayment_state(paymentDTO.getPayment_state());
//            invoice.setRemaining_amount(remainingAmount(invoice.getDiscount_amount(),payment.getPay_amount()));
//            invoice.setRemaining_amount_letter(commandeService.convert(invoice.getRemaining_amount()));
//            payment.setPay_VISA(paymentDTO.getPay_VISA());
//            payment.setInvoice(invoice);
//            paymentRepository.save(payment);
//            payments.add(payment); // Ajouter le paiement à la liste payments
//        }
//        invoice.setPayments(payments);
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
        double percentage = (totalAmount*discount_rate)/100;
        double discount = totalAmount-percentage;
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
        payment.setStatus(Status.COMPLETED);
        payment.setStatus(paymentDTO.getStatus());
        payment.setPayment_state(paymentDTO.getPayment_state());
        paymentRepository.save(payment);
        // Associer le paiement à la facture
        payment.setInvoice(invoice);
        payments.add(payment);

        // Mettre à jour le montant restant à payer
        double remainingAmount = invoice.getRemaining_amount() - payment.getPay_amount();
        invoice.setRemaining_amount(remainingAmount);
        invoice.setRemaining_amount_letter(convertNumber.convert(remainingAmount));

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

        if (remainingAmount == 0 || paymentToRemove.getPay_amount() > remainingAmount) {
            // Le montant restant est déjà de zéro ou le montant du paiement est supérieur au montant restant
            // Il n'est pas possible d'effectuer un paiement supplémentaire
            return;
        }
        // Mettre à jour la facture avec la liste de paiements modifiée
        invoice.setPayments(payments);
        // Enregistrer les modifications dans la base de données
        invoiceRepository.save(invoice);
    }


    public double remainingAmount(double discount_amount , double pay_amount){
        double remaining = discount_amount-pay_amount;
        return remaining;
    }

    @Override
    @Transactional
    public Payment updateInvoicePayment(PaymentDTO paymentDTO,long inv_id,long pay_id){
        Invoice invoice = invoiceRepository.findById(inv_id)
                .orElseThrow(EntityNotFoundException::new);
        List<Payment> payments = invoice.getPayments();

        if (payments == null || payments.isEmpty()) {
            // La liste de paiements est vide, rien à supprimer
            log.info("La liste de paiements est vide, rien à supprimer");
        }

        // Rechercher le paiement à supprimer
        Payment paymentToUpdate = null;
        for (Payment payment : payments) {
            if (payment.getPay_id() == pay_id) {
                paymentToUpdate = payment;
                break;
            }
        }

        if (paymentToUpdate == null) {
            // Le paiement n'a pas été trouvé dans la liste
            log.info("Le paiement n'a pas été trouvé dans la liste");
        }

        Payment payment = new Payment();
        payment.setPay_id(paymentDTO.getPay_id());
        payment.setPaymentMode(paymentDTO.getPaymentMode());
        payment.setPayment_state(paymentDTO.getPayment_state());
        payment.setPayment_date(paymentDTO.getPayment_date());
        payment.setStatus(Status.COMPLETED);
        payment.setSupplier_account_ref(paymentDTO.getSupplier_account_ref());
        payment.setPay_VISA(paymentDTO.getPay_VISA());
        payment.setPay_amount(paymentDTO.getPay_amount());
        paymentRepository.save(payment);
        invoice.setPayments(payments);
        invoiceRepository.save(invoice);

        return payment;
    }

    @Override
    public List<Payment> getInvoicePayments(long inv_id){
        Invoice invoice = invoiceRepository.findById(inv_id).orElseThrow(EntityNotFoundException::new);
        invoice.getPayments();
        return paymentRepository.findAll();
    }


}
