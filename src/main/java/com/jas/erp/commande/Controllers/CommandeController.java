package com.jas.erp.commande.Controllers;


import com.jas.erp.commande.DTO.CommandeDTO;
import com.jas.erp.commande.Models.Commande;
import com.jas.erp.commande.Repository.CommandeRepository;
import com.jas.erp.commande.Service.CommandeService;
import com.jas.erp.commande.Specification.CommandeSpec;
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
                                 @RequestParam(value = "TypeOrder", required = false) String ord_TypeOrder,
                                 @RequestParam(value = "OrderCategory", required = false) String ord_OrderCategory) {
        Specification<Commande> specification = Specification.where(CommandeSpec.hasObject(ord_object).
                or(CommandeSpec.hasReference(ord_reference)).
                or(CommandeSpec.hasTypeOrder(ord_TypeOrder)).
                or(CommandeSpec.hasOrderCategory(ord_OrderCategory)));
        return commandeRepository.findAll(specification);
    }

    @GetMapping("/print/{id}")
    public String printPdf(HttpServletResponse response, @PathVariable int id) throws IOException {
        response.setContentType("application/pdf");
        return commandeService.printPdf(response, id);
    }


    @PostMapping("create")
    ResponseEntity<Commande> create(@RequestBody CommandeDTO commandeDTO){
        return new ResponseEntity<>(commandeService.create(commandeDTO), HttpStatus.CREATED);
    }

    @PutMapping("update")
    ResponseEntity<Commande> update(@RequestBody CommandeDTO commandeDTO){
        return new ResponseEntity<>(commandeService.update(commandeDTO), HttpStatus.CREATED);
    }

}
