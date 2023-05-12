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
@RequestMapping("/Odetails")
public class CommandeDetailsController {

    private final CommandeDetailsService commandeDetailsService;
    private final CommandeDetailsRepository commandeDetailsRepository;

    @GetMapping
    public List<CommandeDetails> findAll(){return commandeDetailsService.findAll();}

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable int id){
        commandeDetailsService.delete(id);}

    @GetMapping("/search")
    public List<CommandeDetails> search(
            @RequestParam(value = "reference", required = false) String ood_reference,
            @RequestParam(value = "productname", required = false) String ood_productdesignation) {
        Specification<CommandeDetails> specification = Specification.
                where(CommandeDetailsSpec.hasReference(ood_reference).
                        or(CommandeDetailsSpec.hasProductName(ood_productdesignation)));
        return commandeDetailsRepository.findAll(specification);
    }

    @GetMapping("/print")
    public String printpdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return commandeDetailsService.printpdf(response);
    }

    @PostMapping("create")
    ResponseEntity<CommandeDetails> create(@RequestBody CommandeDetailDTO commandeDetailDTO){
        return new ResponseEntity<>(commandeDetailsService.create(commandeDetailDTO), HttpStatus.CREATED);
    }

    @PutMapping("update/{id}/prod/{ide}")
    ResponseEntity<CommandeDetails> update(@RequestBody CommandeDetailDTO commandeDetailDTO,@PathVariable int id ,@PathVariable  int ide){
        return new ResponseEntity<>(commandeDetailsService.update(commandeDetailDTO,id,ide), HttpStatus.CREATED);
    }
}
