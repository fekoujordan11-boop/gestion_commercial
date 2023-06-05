package com.jas.erp.sales.service.implement;


import com.jas.erp.sales.DTO.PaymentDTO;
import com.jas.erp.sales.Enums.Status;
import com.jas.erp.sales.model.Invoice;
import com.jas.erp.sales.model.Payment;
import com.jas.erp.sales.repository.InvoiceRepository;
import com.jas.erp.sales.repository.PaymentRepository;
import com.jas.erp.sales.service.PaymentService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;

@Service
@AllArgsConstructor
public class PaymentServiceImpl implements PaymentService {

     private final PaymentRepository paymentRepository;
     private final InvoiceRepository invoiceRepository;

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
