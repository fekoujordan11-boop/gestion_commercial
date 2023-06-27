package com.jas.erp.sales.controller;

import com.jas.erp.sales.DTO.CashDTO;
import com.jas.erp.sales.model.Cash;
import com.jas.erp.sales.model.Payment;
import com.jas.erp.sales.service.CashService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

import java.util.List;

@RestController
@RequestMapping("cash")
@AllArgsConstructor

public class CashController {

    private final CashService cashService;

    @PostMapping("create")
    public ResponseEntity<Cash> openCash(@RequestBody CashDTO cashDTO) throws Exception {
        return new ResponseEntity<>(cashService.createCash(cashDTO), HttpStatus.CREATED);
    }

    @GetMapping("getCash/{cash_id}")
    public Optional<Cash> getCash(@PathVariable Long cash_id){
        return cashService.getCash(cash_id);
    }

    @GetMapping("getAll/{cash_id}")
    public ResponseEntity<List<Payment>>getAllPayment(@PathVariable Long cash_id){
        return new ResponseEntity<>(cashService.getCashPayment(cash_id),HttpStatus.OK);
    }
}
