package com.gestion_commerciale.gestion_commande.Controllers;


import com.gestion_commerciale.gestion_commande.DTO.LivraisonDTO;
import com.gestion_commerciale.gestion_commande.Models.Livraison;
import com.gestion_commerciale.gestion_commande.Service.LivraisonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@RestController
@RequestMapping("/delivery")
public class LivraisonController {

    private final LivraisonService livraisonService;

    public LivraisonController(LivraisonService livraisonService) {
        this.livraisonService = livraisonService;
    }

    @GetMapping
    public List<Livraison> findAll(){return livraisonService.findAll();}

    @DeleteMapping("/list/{id}")
    public void delete(@PathVariable int id){
        livraisonService.delete(id);}

    @PostMapping("/create")
    public ResponseEntity<Livraison> create(@RequestBody LivraisonDTO livraisonDTO){
        return  new ResponseEntity<>(livraisonService.create(livraisonDTO), HttpStatus.CREATED);
    }

    @PutMapping(("/update"))
    public ResponseEntity<Livraison> update(@RequestBody LivraisonDTO livraisonDTO){
        return  new ResponseEntity<>(livraisonService.update(livraisonDTO), HttpStatus.CREATED);
    }

    @GetMapping("/print")
    public String printpdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return livraisonService.printpdf(response);
    }

}
