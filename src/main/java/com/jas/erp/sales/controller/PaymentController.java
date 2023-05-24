package com.jas.erp.sales.controller;

import com.jas.erp.sales.DTO.PaymentDTO;
import com.jas.erp.sales.model.Payment;
import com.jas.erp.sales.service.PaymentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/payment")
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/create")
    public ResponseEntity<Payment> createPayment(PaymentDTO paymentDTO){
        return new ResponseEntity<>(paymentService.createPayment(paymentDTO), HttpStatus.CREATED) ;
    }

    @GetMapping("/AllPayment")
    public ResponseEntity<List<Payment>> getAll(){
        return new ResponseEntity<>(paymentService.getAllPayment(),HttpStatus.OK);
    }
}
