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
    public List<Facture> search(@RequestParam(value = "typeInvoice", required = false) String typeInvoice,
                                @RequestParam(value = "reference", required = false) String reference,
                                @RequestParam(value = "supplierRef", required = false) String supplierRef,
                                @RequestParam(value = "registeredDate", required = false) Date registeredDate,
                                @RequestParam(value = "validationDate", required = false) Date validationDate) {
        Specification<Facture> specification = Specification.where(FactureSpec.hasTypeInvoice(typeInvoice).
                or(FactureSpec.hasReference(reference)).
                or(FactureSpec.hasSupplierRef(supplierRef)).
                or(FactureSpec.hasRegisterDate(registeredDate)).
                or(FactureSpec.hasValidationDate(validationDate)));
        return factureRepository.findAll(specification);
    }

    @PostMapping("create/{custId}/{supId}")
    ResponseEntity<Facture> create(@RequestBody FactureDTO factureDTO,@PathVariable long custId,@PathVariable long supId){
        return new ResponseEntity<>(factureService.create(factureDTO,custId,supId), HttpStatus.CREATED);
    }

    @GetMapping("/print/{id}")
    public String printPdf(HttpServletResponse response, @PathVariable int id) throws IOException {
        response.setContentType("application/pdf");
        return factureService.printPdf(response, id);
    }
}
