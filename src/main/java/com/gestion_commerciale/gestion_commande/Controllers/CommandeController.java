package com.gestion_commerciale.gestion_commande.Controllers;


import com.gestion_commerciale.gestion_commande.Models.Commande;
import com.gestion_commerciale.gestion_commande.Repository.CommandeRepository;
import com.gestion_commerciale.gestion_commande.Service.CommandeService;
import com.gestion_commerciale.gestion_commande.Specification.CommandeSpec;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Optional;


@AllArgsConstructor
@RestController
@RequestMapping("/order")
public class CommandeController {

    private final CommandeService commandeService;
    private final CommandeRepository commandeRepository;



    @DeleteMapping("{id}")
    public void delete(@PathVariable int id){commandeService.delete(id);}

    @GetMapping
    public List<Commande> findAll(){return commandeService.findAll();}

    @GetMapping("/list/{id}")
    public Optional<Commande> getOrder(@PathVariable  int id){return commandeService.getOrder(id);}

    @GetMapping("/search")
    public List<Commande> search(@RequestParam(value = "object", required = false) String ord_object,
                                 @RequestParam(value = "reference", required = false) String ord_reference,
                                 @RequestParam(value = "typeorder", required = false) String ord_typeorder,
                                 @RequestParam(value = "ordercategory", required = false) Date ord_ordercategory) {
        Specification<Commande> specification = Specification.where(CommandeSpec.hasObject(ord_object).
                or(CommandeSpec.hasReference(ord_reference)).
                or(CommandeSpec.hasTypeOrder(ord_typeorder)).
                or(CommandeSpec.hasOrderCategory( ord_ordercategory)));
        return commandeRepository.findAll(specification);
    }

    @GetMapping("/print")
    public String printpdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return commandeService.printpdf(response);
    }

}
