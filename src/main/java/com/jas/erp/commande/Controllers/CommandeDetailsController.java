package com.jas.erp.commande.Controllers;

import com.jas.erp.commande.DTO.CommandeDetailDTO;
import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.commande.Repository.CommandeDetailsRepository;
import com.jas.erp.commande.Service.CommandeDetailsService;
import com.jas.erp.commande.Specification.CommandeDetailsSpec;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@AllArgsConstructor
@RestController
@RequestMapping("/kyria")
public class CommandeDetailsController {

    private final CommandeDetailsService commandeDetailsService;
    private final CommandeDetailsRepository commandeDetailsRepository;

    @GetMapping("ODetails/list")
    public List<CommandeDetails> findAll(){return commandeDetailsService.findAll();}

    @DeleteMapping("ODetails/delete/{id}")
    public void delete(@PathVariable int id){
        commandeDetailsService.delete(id);}

    @GetMapping("ODetails/search")
    public List<CommandeDetails> search(
            @RequestParam(value = "reference", required = false) String reference,
            @RequestParam(value = "productName", required = false) String productDesignation) {
        Specification<CommandeDetails> specification = Specification.
                where(CommandeDetailsSpec.hasReference(reference).
                        or(CommandeDetailsSpec.hasProductName(productDesignation)));
        return commandeDetailsRepository.findAll(specification);
    }

    @PostMapping("ODetails/create/{id}")
    ResponseEntity<CommandeDetails> create(@RequestBody CommandeDetailDTO commandeDetailDTO,@PathVariable int id){
        return new ResponseEntity<>(commandeDetailsService.create(commandeDetailDTO,id), HttpStatus.CREATED);
    }

    @PutMapping("ODetails/update/{id}/{ide}")
    ResponseEntity<CommandeDetails> update(@RequestBody CommandeDetailDTO commandeDetailDTO,@PathVariable int id ,@PathVariable  int ide){
        return new ResponseEntity<>(commandeDetailsService.update(commandeDetailDTO,id,ide), HttpStatus.CREATED);
    }
}
