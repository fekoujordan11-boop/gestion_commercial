package com.jas.erp.sales.controller;

import com.jas.erp.sales.DTO.BillPayDTO;
import com.jas.erp.sales.model.BillPay;
import com.jas.erp.sales.service.BillPayService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/kyria")

public class BillPayController {
    private final BillPayService billPayService;


    @PostMapping("/billPay/create/invoice/{inv_id}/cash/{cash_id}/payment/{pay_id}")
    public ResponseEntity<BillPay> addBillPay(@RequestBody BillPayDTO billPayDTO , @PathVariable Long cash_id,@PathVariable Long pay_id,@PathVariable Long inv_id){
        return new ResponseEntity<>(billPayService.addBillPay(billPayDTO, cash_id, pay_id, inv_id), HttpStatus.CREATED);
    }
}
