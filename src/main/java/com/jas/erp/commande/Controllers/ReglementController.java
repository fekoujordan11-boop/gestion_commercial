package com.jas.erp.commande.Controllers;

import com.jas.erp.commande.DTO.ReglementDTO;
import com.jas.erp.commande.Models.Reglement;
import com.jas.erp.commande.Repository.ReglementRepository;
import com.jas.erp.commande.Service.ReglementService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/payment")
public class ReglementController {

    private final ReglementService reglementService;
    private final ReglementRepository reglementRepository;

    @GetMapping
    public List<Reglement> findAll(){return reglementService.findAll();}

    @GetMapping("/list/{id}")
    public Optional<Reglement> getPayment(@PathVariable int id){return reglementService.getPayment(id);}


    @PostMapping("/create/{custId}/{supId}")
    public ResponseEntity<Reglement> create(@RequestBody ReglementDTO reglementDTO,@PathVariable long custId,@PathVariable long supId) throws Exception {
        return  new ResponseEntity<>(reglementService.create(reglementDTO,custId,supId), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<Reglement> update(@RequestBody ReglementDTO reglementDTO){
        return  new ResponseEntity<>(reglementService.update(reglementDTO), HttpStatus.CREATED);
    }

    @GetMapping("/print")
    public String printPdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return reglementService.printPdf(response,reglementRepository.findAll());
    }

    @PostMapping("/confirm/{id}")
    public Optional<Reglement> confirm(@PathVariable int id){
        return reglementService.confirmPayment(id);
    }

    @DeleteMapping("{invId}/{payId}")
    public void delete(@PathVariable int invId,@PathVariable int payId){reglementService.delete(invId,payId);}

}
