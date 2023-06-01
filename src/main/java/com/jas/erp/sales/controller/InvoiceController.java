package com.jas.erp.sales.controller;

import com.jas.erp.sales.DTO.InvoiceDTO;
import com.jas.erp.sales.model.Invoice;
import com.jas.erp.sales.service.InvoiceService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("invoice")
public class InvoiceController {

    private final InvoiceService invoiceService;

    @PostMapping("/create/commandId/{commandId}/details/{cmDetailsId}")
    public ResponseEntity<Invoice> generateInvoice(@RequestBody InvoiceDTO invoiceDTO, @PathVariable int commandId, @PathVariable int cmDetailsId){
        return new ResponseEntity<>(invoiceService.GenerateInvoice(invoiceDTO,commandId,cmDetailsId), HttpStatus.CREATED);
    }
}
