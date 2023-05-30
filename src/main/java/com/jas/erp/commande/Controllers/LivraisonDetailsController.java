package com.jas.erp.commande.Controllers;

import com.jas.erp.commande.DTO.LivraisonDetailsDTO;
import com.jas.erp.commande.Models.LivraisonDetails;
import com.jas.erp.commande.Repository.LivraisonDetailsRepository;
import com.jas.erp.commande.Service.LivraisonDetailsService;
import com.jas.erp.commande.Specification.LivraisonDetailSpec;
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

    @PutMapping("/update/id/prod/ide")
    public ResponseEntity<LivraisonDetails> update(@RequestBody LivraisonDetailsDTO livraisonDetailsDTO,@PathVariable int id ,@PathVariable  int ide){
        return new ResponseEntity<>(livraisonDetailsService.update(livraisonDetailsDTO,id,ide), HttpStatus.CREATED);
    }

    @GetMapping("/search")
    public List<LivraisonDetails> search(
            @RequestParam(value = "productDesignation", required = false) String dld_productDesignation,
            @RequestParam(value = "unitOrder", required = false) String dld_unitOrder,
            @RequestParam(value = "unitSupply", required = false) String dld_unitSupply) {
        Specification<LivraisonDetails> specification = Specification.
                where(LivraisonDetailSpec.hasProductDesignation(dld_productDesignation).
                        or(LivraisonDetailSpec.hasUnitOrder(dld_unitOrder)).
                        or(LivraisonDetailSpec.hasUnitSupply(dld_unitSupply)));
        return livraisonDetailsRepository.findAll(specification);
    }

    @GetMapping("/print")
    public String printPdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return livraisonDetailsService.printpdf(response,livraisonDetailsRepository.findAll());
    }

}
