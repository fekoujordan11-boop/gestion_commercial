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
@RequestMapping("/kyria")
public class CommandeController {

    private final CommandeService commandeService;
    private final CommandeRepository commandeRepository;

    @DeleteMapping("order/{id}")
    public void delete(@PathVariable int id){commandeService.delete(id);}

    @GetMapping("order/list")
    public List<Commande> findAll(){return commandeService.findAll();}

    @GetMapping("order/list/{id}")
    public Optional<Commande> getOrder(@PathVariable  int id){return commandeService.getOrder(id);}

    @GetMapping("order/search")
    public List<Commande> search(@RequestParam(value = "object", required = false) String object,
                                 @RequestParam(value = "reference", required = false) String reference,
                                 @RequestParam(value = "TypeOrder", required = false) String typeOrder,
                                 @RequestParam(value = "OrderCategory", required = false) String orderCategory) {
        Specification<Commande> specification = Specification.where(CommandeSpec.hasObject(object).
                or(CommandeSpec.hasReference(reference)).
                or(CommandeSpec.hasTypeOrder(typeOrder)).
                or(CommandeSpec.hasOrderCategory(orderCategory)));
        return commandeRepository.findAll(specification);
    }

    @GetMapping("order/print/{id}")
    public void printPdf(HttpServletResponse response, @PathVariable int id) throws IOException {
//        response.setContentType("application/pdf");
         commandeService.printPdf(response, id);
    }


    @PostMapping("order/create/{id}")
    ResponseEntity<Commande> create(@RequestBody CommandeDTO commandeDTO, @PathVariable long id){
        return new ResponseEntity<>(commandeService.create(commandeDTO,id), HttpStatus.CREATED);
    }

    @PutMapping("order/update/{id}")
    ResponseEntity<Commande> update(@RequestBody CommandeDTO commandeDTO, @PathVariable long id){
        return new ResponseEntity<>(commandeService.update(commandeDTO,id), HttpStatus.CREATED);
    }

}
