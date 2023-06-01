package com.jas.erp.sales.controller;

import com.jas.erp.sales.DTO.PaymentDTO;
import com.jas.erp.sales.model.Payment;
import com.jas.erp.sales.service.PaymentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/pay")
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/create")
    public ResponseEntity<Payment> createPayment(@RequestBody PaymentDTO paymentDTO){
        return new ResponseEntity<>(paymentService.createPayment(paymentDTO), HttpStatus.CREATED) ;
    }

    @PostMapping("/update")
    public ResponseEntity<Payment> updatePayment(@RequestBody PaymentDTO paymentDTO){
        return new ResponseEntity<>(paymentService.UpdatePayment(paymentDTO), HttpStatus.CREATED) ;
    }

    @GetMapping("/AllPayment")
    public ResponseEntity<List<Payment>> getAll(){
        return new ResponseEntity<>(paymentService.getAllPayment(),HttpStatus.OK);
    }

    @PostMapping("/cancel/{pay_id}")
    public ResponseEntity<Payment> cancelPayment(@PathVariable Long pay_id){
        return new ResponseEntity<>(paymentService.cancelPayment(pay_id),HttpStatus.OK);
    }

    @PostMapping("/confirmed/{pay_id}")
    public ResponseEntity<Payment> confirmedPay(@PathVariable Long pay_id){
        return new ResponseEntity<>(paymentService.paymentConfirmed(pay_id),HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Payment> assignPay(@PathVariable Long invoiceId, @PathVariable Long paymentId){
        return new ResponseEntity<>(paymentService.assignPayment(invoiceId,paymentId),HttpStatus.OK) ;
    }

    @DeleteMapping("/delete/{pay_id}")
    public void delete(@PathVariable Long pay_id){
        paymentService.deletePayment(pay_id);
    }
}
