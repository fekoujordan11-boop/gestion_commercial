package com.jas.erp.sales.service.implement;


import com.jas.erp.commande.Service.CommandeService;
import com.jas.erp.sales.DTO.PaymentDTO;
import com.jas.erp.sales.Enums.Status;
import com.jas.erp.sales.model.Cash;
import com.jas.erp.sales.model.Invoice;
import com.jas.erp.sales.model.Payment;
import com.jas.erp.sales.repository.CashRepository;
import com.jas.erp.sales.repository.InvoiceRepository;
import com.jas.erp.sales.repository.PaymentRepository;
import com.jas.erp.sales.service.PaymentService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class PaymentServiceImpl implements PaymentService {

     private final PaymentRepository paymentRepository;
     private final InvoiceRepository invoiceRepository;
     private final CashRepository  cashRepository;
     private final CommandeService commandeService;


    @Override
    public Payment createPaymentAndAssignToCash(PaymentDTO paymentDTO, Long cashId, Long inv_id) throws Exception {
        Cash cash = cashRepository.findById(cashId).orElseThrow(EntityNotFoundException::new);
        Invoice invoice = invoiceRepository.findById(inv_id).orElseThrow(EntityNotFoundException::new);

        if (cash == null) {
            throw new Exception("La caisse n'existe pas.");
        }

        if (!cash.isCashOpen()) {
            throw new Exception("La caisse est fermée. Impossible d'effectuer le paiement.");
        }

        if(cash != null){

        }

        Payment payment = new Payment();
        payment.setPay_amount(paymentDTO.getPay_amount());
        payment.setPay_amount_letter(commandeService.convert(paymentDTO.getPay_amount()));
        payment.setPaymentMode(paymentDTO.getPaymentMode());
        payment.setPayment_date(new Date());
        payment.setSupplier_account_ref(paymentDTO.getSupplier_account_ref());
        payment.setPay_VISA(paymentDTO.getPay_VISA());
        payment.setPayment_state(paymentDTO.getPayment_state());
        payment.setStatus(Status.COMPLETED);
        payment.setInvoice(invoice);
        cash.setCSH_entries(paymentDTO.getPay_amount());
        cash.getPaymentList().add(payment);

        // Mettre à jour la valeur de csh_entries en ajoutant le montant du nouveau paiement à la valeur précédent
        payment.setCash(cash);
        double totalEntries = 0.0;
        List<Payment> payments = cash.getPaymentList();
        if (payments != null) {
            for (Payment p : payments) {
                totalEntries += p.getPay_amount();
            }
        }
        cash.setCSH_entries(totalEntries);
        cashRepository.save(cash);
        invoiceRepository.save(invoice);
        Payment savedPayment = paymentRepository.save(payment);

        // Mettre à jour les montants de la facture
        double totalPaymentsAmount = 0.0;

        // Récupérer tous les paiements liés à la facture
        List<Payment> payments1 = paymentRepository.findAllByInvoice(invoice);

        // Calculer le montant total des paiements
        for (Payment p : payments1) {
            totalPaymentsAmount += p.getPay_amount();
        }

        // Calculer le remaining_amount en soustrayant le montant total des paiements du discount_amount
        double remainingAmount = invoice.getDiscount_amount() - totalPaymentsAmount;


        invoice.setRemaining_amount(remainingAmount);
        invoiceRepository.save(invoice);

        return savedPayment;
    }

    @Override
    public void removePaymentFromInvoice(long invoiceId, long paymentId) {
        Invoice invoice = invoiceRepository.findById(invoiceId).orElseThrow(EntityNotFoundException::new);
        Payment payment = paymentRepository.findById(paymentId).orElseThrow(EntityNotFoundException::new);

        // Vérifier si le paiement appartient à la facture spécifiée
        if (!invoice.getPayments().contains(payment)) {
            throw new IllegalArgumentException("Le paiement spécifié n'est pas associé à la facture.");
        }

        // Mettre à jour le remaining_amount en ajoutant le montant du paiement à supprimer
        double remainingAmount = invoice.getRemaining_amount() + payment.getPay_amount();
        invoice.setRemaining_amount(remainingAmount);

        // Retirer le paiement de la liste des paiements de la facture
        invoice.getPayments().remove(payment);
        payment.setInvoice(null); // Dissocier le paiement de la facture
        paymentRepository.delete(payment); // Supprimer le paiement de la base de données

        invoiceRepository.save(invoice);
    }



    @Override
    public Payment createPayment(PaymentDTO paymentDTO) {
        Payment payment = new Payment();
        return CenterPayment(paymentDTO, payment);
    }

    @Override
    public Payment UpdatePayment(PaymentDTO paymentDTO) {
        Payment payment = new Payment();
        payment.setPay_id(paymentDTO.getPay_id());
        return CenterPayment(paymentDTO, payment);
    }

    private Payment CenterPayment(PaymentDTO paymentDTO, Payment payment) {
        payment.setPayment_state(paymentDTO.getPayment_state());
        payment.setPaymentMode(paymentDTO.getPaymentMode());
        payment.setPay_amount(paymentDTO.getPay_amount());
        payment.setPay_VISA(paymentDTO.getPay_VISA());
        payment.setPayment_date(paymentDTO.getPayment_date());
        payment.setSupplier_account_ref(paymentDTO.getSupplier_account_ref());
        paymentRepository.save(payment);
        return payment;
    }


    @Override
    public List<Payment> getAllPayment() {
        return paymentRepository.findAll();
    }

    @Override
    public void deletePayment(Long pay_id) {
      paymentRepository.deleteById(pay_id);
    }

    @Override
    public Payment assignPayment(Long invoiceId, Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId).orElseThrow(EntityNotFoundException::new);
        Invoice invoice = invoiceRepository.findById(invoiceId).orElseThrow(EntityNotFoundException::new);

        if(invoice != null && payment != null){
            payment.setInvoice(invoice);
            return paymentRepository.save(payment);
        }
        return null;
    }

    @Override
    public Payment paymentConfirmed(Long pay_id) {
        Payment payment = paymentRepository.findById(pay_id).orElseThrow(EntityNotFoundException::new);
        payment.setStatus(Status.CONFIRMED);
        paymentRepository.save(payment);
        return payment;
    }

    @Override
    public Payment cancelPayment(Long pay_id) {
        Payment payment =paymentRepository.findById(pay_id).orElseThrow(EntityNotFoundException::new);
        payment.setStatus(Status.CANCELED);
        paymentRepository.save(payment);
        return payment;
    }


}
