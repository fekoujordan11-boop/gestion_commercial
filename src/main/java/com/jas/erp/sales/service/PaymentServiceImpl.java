package com.jas.erp.sales.service;

import com.jas.erp.sales.DTO.PaymentDTO;
import com.jas.erp.sales.model.Payment;
import com.jas.erp.sales.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService{

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public Payment createPayment(PaymentDTO paymentDTO) {
        Payment payment = new Payment();
        payment.setPaymentMode(paymentDTO.getPaymentMode());
        payment.setPay_VISA(paymentDTO.getPay_VISA());
        payment.setPay_amount(paymentDTO.getPay_amount());
        payment.setSupplier_account_ref(paymentDTO.getSupplier_account_ref());
        payment.setPayment_state(paymentDTO.getPayment_state());
        paymentRepository.save(payment);
        return payment;
    }

    @Override
    public List<Payment> getAllPayment() {
        return paymentRepository.findAll();
    }
}
