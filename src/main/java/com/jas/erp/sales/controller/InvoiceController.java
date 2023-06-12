package com.jas.erp.sales.controller;

import com.jas.erp.sales.DTO.InvoiceDTO;
import com.jas.erp.sales.DTO.PaymentDTO;
import com.jas.erp.sales.model.Invoice;
import com.jas.erp.sales.model.Payment;
import com.jas.erp.sales.service.InvoiceService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("invoice")
public class InvoiceController {

    private final InvoiceService invoiceService;

    @PostMapping("/create/commandId/{commandId}/details/{cmDetailsId}")
    public ResponseEntity<Invoice> generateInvoice(@RequestBody InvoiceDTO invoiceDTO, @PathVariable int commandId, @PathVariable int cmDetailsId){
        return new ResponseEntity<>(invoiceService.GenerateInvoice(invoiceDTO,commandId,cmDetailsId), HttpStatus.CREATED);
    }

    @PostMapping("/inv/{inv_id}")
    public void addPaymentInvoice(@RequestBody PaymentDTO paymentDTO,@PathVariable long inv_id){
        invoiceService.addPaymentToInvoice(inv_id, paymentDTO);
    }

    @PutMapping("update/invoice/{inv_id}/payment/{pay_id}")
    public ResponseEntity<Payment> updateInvoicePay(@RequestBody PaymentDTO paymentDTO,@PathVariable long pay_id,@PathVariable long inv_id){
        return new ResponseEntity<>(invoiceService.updateInvoicePayment(paymentDTO,pay_id,inv_id),HttpStatus.OK);
    }

    @PostMapping("/inv/cancel/inv/{inv_id}/payment/{paymentId}")
    public void removePaymentInvoice(@PathVariable long paymentId,@PathVariable long inv_id){
        invoiceService.removePaymentFromInvoice(inv_id, paymentId);
    }

    @GetMapping("/getInv/{inv_id}")
    public Optional<Invoice> getInvoice(@PathVariable long inv_id){
        return invoiceService.getInv(inv_id);
    }

    @GetMapping("invPay/{inv_id}")
    public List<Payment> getInvoicePayment(@PathVariable long inv_id){
        return invoiceService.getInvoicePayments(inv_id);
    }
}
