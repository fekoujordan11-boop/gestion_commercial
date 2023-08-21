package com.jas.erp.commande.Controllers;


import com.jas.erp.commande.DTO.LivraisonDTO;
import com.jas.erp.commande.Models.Livraison;
import com.jas.erp.commande.Service.LivraisonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@RestController
@RequestMapping("/kyria")
public class LivraisonController {
    private final LivraisonService livraisonService;

    public LivraisonController(LivraisonService livraisonService) {
        this.livraisonService = livraisonService;
    }

    @GetMapping("delivery/list")
    public List<Livraison> findAll(){return livraisonService.findAll();}

    @DeleteMapping("delivery/list/{id}")
    public void delete(@PathVariable int id){
        livraisonService.delete(id);}

    @PostMapping("delivery/create")
    public ResponseEntity<Livraison> create(@RequestBody LivraisonDTO livraisonDTO){
        return  new ResponseEntity<>(livraisonService.create(livraisonDTO), HttpStatus.CREATED);
    }

    @PutMapping(("delivery/update"))
    public ResponseEntity<Livraison> update(@RequestBody LivraisonDTO livraisonDTO){
        return  new ResponseEntity<>(livraisonService.update(livraisonDTO), HttpStatus.CREATED);
    }

    @GetMapping("delivery/print/{id}")
    public String printPdf(HttpServletResponse response,@PathVariable int id) throws IOException {
        response.setContentType("application/pdf");
        return livraisonService.printPdf(response,id);
    }

}
