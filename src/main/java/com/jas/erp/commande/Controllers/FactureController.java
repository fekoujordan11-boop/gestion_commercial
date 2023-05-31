package com.jas.erp.commande.Controllers;


import com.jas.erp.commande.DTO.FactureDTO;
import com.jas.erp.commande.Models.Facture;
import com.jas.erp.commande.Repository.FactureRepository;
import com.jas.erp.commande.Service.FactureService;
import com.jas.erp.commande.Specification.FactureSpec;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Optional;


@AllArgsConstructor
@RestController
@RequestMapping("/invoice")
public class FactureController {


    private final FactureService factureService;
    private final FactureRepository factureRepository;



    @GetMapping
    public List<Facture> findAll(){return factureService.findAll();}

    @GetMapping("/list/{id}")
    public Optional<Facture> getInvoice(@PathVariable int id){return factureService.getInvoice(id);}

    @GetMapping("/search")
    public List<Facture> search(@RequestParam(value = "typeInvoice", required = false) String inv_TypeInvoice,
                                @RequestParam(value = "reference", required = false) String inv_reference,
                                @RequestParam(value = "supplierRef", required = false) String inv_SupplierRef,
                                @RequestParam(value = "registeredDate", required = false) Date inv_RegisteredDate,
                                @RequestParam(value = "validationDate", required = false) Date inv_ValidationDate) {
        Specification<Facture> specification = Specification.where(FactureSpec.hasTypeInvoice(inv_TypeInvoice).
                or(FactureSpec.hasReference(inv_reference)).
                or(FactureSpec.hasSupplierRef(inv_SupplierRef)).
                or(FactureSpec.hasRegisterDate(inv_RegisteredDate)).
                or(FactureSpec.hasValidationDate(inv_ValidationDate)));
        return factureRepository.findAll(specification);
    }

    @PostMapping("create")
    ResponseEntity<Facture> create(@RequestBody FactureDTO factureDTO){
        return new ResponseEntity<>(factureService.create(factureDTO), HttpStatus.CREATED);
    }

//    @PutMapping("update")
//    ResponseEntity<Facture> update(@RequestBody FactureDTO factureDTO){
//        return new ResponseEntity<>(factureService.update(factureDTO), HttpStatus.CREATED);
//    }

    @GetMapping("/print/{id}")
    public String printpdf(HttpServletResponse response, @PathVariable int id) throws IOException {
        response.setContentType("application/pdf");
        return factureService.printpdf(response, id);
    }
}
