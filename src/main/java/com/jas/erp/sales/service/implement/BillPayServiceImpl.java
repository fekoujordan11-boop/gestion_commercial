package com.jas.erp.sales.service.implement;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.sales.DTO.BillPayDTO;
import com.jas.erp.sales.model.BillPay;
import com.jas.erp.sales.model.Cash;
import com.jas.erp.sales.model.Invoice;
import com.jas.erp.sales.model.Payment;
import com.jas.erp.sales.repository.BillPayRepository;
import com.jas.erp.sales.repository.CashRepository;
import com.jas.erp.sales.repository.InvoiceRepository;
import com.jas.erp.sales.repository.PaymentRepository;
import com.jas.erp.sales.service.BillPayService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor

public class BillPayServiceImpl implements BillPayService {

    private final BillPayRepository billPayRepository;
    private final InvoiceRepository invoiceRepository;
    private final CashRepository cashRepository;
    private final PaymentRepository paymentRepository;

    @Override
    public BillPay addBillPay(BillPayDTO billPayDTO, Long inv_id, Long cash_id, Long pay_id) {
        Invoice invoice = invoiceRepository.findById(inv_id).orElseThrow(()-> new ApiRequestException("cette facture n'existe pas"));
        Cash cash = cashRepository.findById(cash_id).orElseThrow(()-> new ApiRequestException("cette caisse n'existe pas"));
        Payment payment = paymentRepository.findById(pay_id).orElseThrow(()-> new ApiRequestException("ce payment  n'existe pas"));

        BillPay billPay = new BillPay();
        billPay.setModePayment(payment.getPaymentMode());
        billPay.setInvoiceAmount(invoice.getDiscount_amount());
        billPay.setReceiveAmount(payment.getPay_amount());
        billPay.setReturnAmount(billPayDTO.getReturnAmount());
        billPay.setSold(cash.getCSH_entries());
        billPayRepository.save(billPay);
        return billPay;
    }
}
