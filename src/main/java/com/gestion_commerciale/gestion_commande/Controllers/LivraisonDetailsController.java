package com.gestion_commerciale.gestion_commande.Controllers;

import com.gestion_commerciale.gestion_commande.DTO.LivraisonDetailsDTO;
import com.gestion_commerciale.gestion_commande.Models.LivraisonDetails;
import com.gestion_commerciale.gestion_commande.Repository.LivraisonDetailsRepository;
import com.gestion_commerciale.gestion_commande.Service.LivraisonDetailsService;
import com.gestion_commerciale.gestion_commande.Specification.LivraisonDetailSpec;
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
@RequestMapping("/Ddetails")
public class LivraisonDetailsController {

    private final LivraisonDetailsService livraisonDetailsService;
    private final LivraisonDetailsRepository livraisonDetailsRepository;


    @GetMapping
    public List<LivraisonDetails> findAll(){ return livraisonDetailsService.findAll();}

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable int id){
        livraisonDetailsService.delete(id);}

    @PostMapping("/create")
    public ResponseEntity<LivraisonDetails> create(@RequestBody LivraisonDetailsDTO livraisonDetailsDTO){
        return new ResponseEntity<>(livraisonDetailsService.create(livraisonDetailsDTO), HttpStatus.CREATED);
    }

      @PutMapping("/update")
    public ResponseEntity<LivraisonDetails> update(@RequestBody LivraisonDetailsDTO livraisonDetailsDTO){
        return new ResponseEntity<>(livraisonDetailsService.update(livraisonDetailsDTO), HttpStatus.CREATED);
    }

    @GetMapping("/search")
    public List<LivraisonDetails> search(
            @RequestParam(value = "productdesignation", required = false) String dld_productdesignation,
            @RequestParam(value = "unitorder", required = false) String dld_unitorder,
            @RequestParam(value = "unitsupply", required = false) String dld_unitsupply) {
        Specification<LivraisonDetails> specification = Specification.
                where(LivraisonDetailSpec.hasProductDesignation(dld_productdesignation).
                or(LivraisonDetailSpec.hasUnitOrder(dld_unitorder)).
                or(LivraisonDetailSpec.hasUnitSupply(dld_unitsupply)));
        return livraisonDetailsRepository.findAll(specification);
    }

    @GetMapping("/print")
    public String printpdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return livraisonDetailsService.printpdf(response,livraisonDetailsRepository.findAll());
    }

}
