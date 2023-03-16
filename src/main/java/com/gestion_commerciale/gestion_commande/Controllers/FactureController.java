package com.gestion_commerciale.gestion_commande.Controllers;


import com.gestion_commerciale.gestion_commande.Models.Facture;
import com.gestion_commerciale.gestion_commande.Repository.FactureRepository;
import com.gestion_commerciale.gestion_commande.Service.FactureService;
import com.gestion_commerciale.gestion_commande.Specification.FactureSpec;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;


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
    public List<Facture> search(@RequestParam(value = "typeinvoice", required = false) String inv_typeinvoice,
                                @RequestParam(value = "reference", required = false) String inv_reference,
                                @RequestParam(value = "supplierref", required = false) String inv_supplierref,
                                @RequestParam(value = "registereddate", required = false) Date inv_registereddate,
                                @RequestParam(value = "validationdate", required = false) Date inv_validationdate) {
        Specification<Facture> specification = Specification.where(FactureSpec.hasTypeInvoice(inv_typeinvoice).
                        or(FactureSpec.hasReference(inv_reference)).
                        or(FactureSpec.hasSupplierRef(inv_supplierref)).
                        or(FactureSpec.hasRegisterDate(inv_registereddate)).
                        or(FactureSpec.hasValidationDate(inv_validationdate)));
        return factureRepository.findAll(specification);
    }
}
