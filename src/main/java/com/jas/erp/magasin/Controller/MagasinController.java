package com.jas.erp.magasin.Controller;

import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.magasin.DTO.MagasinDTO;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Repository.MagasinRepository;
import com.jas.erp.magasin.Response.MagasinResponse;
import com.jas.erp.magasin.Response.MagasinUpdateResponse;
import com.jas.erp.magasin.Service.MagasinService;
import com.jas.erp.magasin.Specification.MagasinSpec;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/kyria")
public class MagasinController {

    private final MagasinRepository magasinRepository;
    private final MagasinService magasinService;

    public MagasinController(MagasinRepository magasinRepository, MagasinService magasinService) {
        this.magasinRepository = magasinRepository;
        this.magasinService = magasinService;
    }

    @GetMapping("magasin/list")
    public List<Magasin> getAllMagasin(){return magasinRepository.findAll();}

    @GetMapping("magasin/{id}")
    public ResponseEntity<Magasin> getMagasinById(@PathVariable int id){
        Magasin mag = magasinRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("la magasin n'existe pas pour l'id:" +id));
    return ResponseEntity.ok(mag);
    }

    @GetMapping("magasin/all")
    public List<MagasinResponse> allMagasin(){return magasinService.allMagasin();}

    @PostMapping("magasin/create/person/{id}")
    public ResponseEntity<MagasinResponse> createMagasin(@RequestBody MagasinDTO magasinDTO, @PathVariable long id){
        return new ResponseEntity<>(magasinService.createMagasin(magasinDTO,id), HttpStatus.CREATED);
    }

    @PutMapping("magasin/update/mag/{id}/person/{perId}")
    public ResponseEntity<MagasinUpdateResponse> updateMagasin(@RequestBody MagasinDTO magasinDTO, @PathVariable int id, @PathVariable long perId){
        return new ResponseEntity<>(magasinService.updateMagasin(magasinDTO,id,perId), HttpStatus.CREATED);
    }

    @DeleteMapping("magasin/{id}")
    public void deleteMagasin(@PathVariable("id") int id){magasinService.deleteMagasin(id);}

    @GetMapping("magasin/search")
    public List<Magasin> searchMagasin(@RequestParam(value = "location", required = false) String location,
                                       @RequestParam(value = "manager", required = false) String manager) {
        Specification<Magasin> specification = Specification.where(MagasinSpec.hasLocation(location).or(MagasinSpec.hasManager(manager)));
        return magasinRepository.findAll(specification);
    }

    @GetMapping("magasin/print")
    public String printPdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return magasinService.printPdf(response,magasinRepository.findAll());
    }


}
