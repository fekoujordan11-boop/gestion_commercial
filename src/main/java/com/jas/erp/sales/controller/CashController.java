package com.jas.erp.sales.controller;

import com.jas.erp.sales.DTO.CashDTO;
import com.jas.erp.sales.model.Cash;
import com.jas.erp.sales.model.Payment;
import com.jas.erp.sales.service.CashService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor

public class CashController {

    private final CashService cashService;

    @PostMapping("/cash/create")
    public ResponseEntity<Cash> openCash(@RequestBody CashDTO cashDTO) throws Exception {
        return new ResponseEntity<>(cashService.createCash(cashDTO), HttpStatus.CREATED);
    }

    @GetMapping("/cash/getCash/{cash_id}")
    public Optional<Cash> getCash(@PathVariable Long cash_id){
        return cashService.getCash(cash_id);
    }

    @GetMapping("/cash/getPays/{cash_id}")
    public ResponseEntity<List<Payment>> getCashPayment(@PathVariable Long cash_id, Date startDate, Date endDate){
        return new ResponseEntity<>(cashService.getCashPayment(cash_id,startDate,endDate),HttpStatus.OK);
    }

    @PostMapping("/cash/close/{cash_id}")
    public void closeCash(@PathVariable Long cash_id){
        cashService.closeCash(cash_id);
    }
}
