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
@RequestMapping("/kyria")
public class LivraisonDetailsController {

    private final LivraisonDetailsService livraisonDetailsService;
    private final LivraisonDetailsRepository livraisonDetailsRepository;

    @GetMapping("DDetails/list")
    public List<LivraisonDetails> findAll(){ return livraisonDetailsService.findAll();}

    @DeleteMapping("DDetails/delete/{id}")
    public void delete(@PathVariable int id){
        livraisonDetailsService.delete(id);}

    @PostMapping("DDetails/create")
    public ResponseEntity<LivraisonDetails> create(@RequestBody LivraisonDetailsDTO livraisonDetailsDTO){
        return new ResponseEntity<>(livraisonDetailsService.create(livraisonDetailsDTO), HttpStatus.CREATED);
    }

    @PutMapping("DDetails/update/{id}/liv/{ide}")
    public ResponseEntity<LivraisonDetails> update(@RequestBody LivraisonDetailsDTO livraisonDetailsDTO,@PathVariable int id ,@PathVariable  int ide){
        return new ResponseEntity<>(livraisonDetailsService.update(livraisonDetailsDTO,id,ide), HttpStatus.CREATED);
    }

    @GetMapping("DDetails/search")
    public List<LivraisonDetails> search(
            @RequestParam(value = "productDesignation", required = false) String productDesignation,
            @RequestParam(value = "unitOrder", required = false) String unitOrder,
            @RequestParam(value = "unitSupply", required = false) String unitSupply) {
        Specification<LivraisonDetails> specification = Specification.
                where(LivraisonDetailSpec.hasProductDesignation(productDesignation).
                        or(LivraisonDetailSpec.hasUnitOrder(unitOrder)).
                        or(LivraisonDetailSpec.hasUnitSupply(unitSupply)));
        return livraisonDetailsRepository.findAll(specification);
    }

    @GetMapping("DDetails/print")
    public String printPdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return livraisonDetailsService.printPdf(response,livraisonDetailsRepository.findAll());
    }

}
