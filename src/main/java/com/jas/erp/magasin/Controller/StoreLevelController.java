package com.jas.erp.magasin.Controller;


import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.magasin.DTO.StoreLevelDTO;
import com.jas.erp.magasin.Entity.StoreLevel;
import com.jas.erp.magasin.Repository.StoreLevelRepository;
import com.jas.erp.magasin.Service.StoreLevelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/kyria")
public class StoreLevelController {
    private final StoreLevelRepository storeLevelRepository;
    private final StoreLevelService storeLevelService;

    public StoreLevelController(StoreLevelRepository storeLevelRepository, StoreLevelService storeLevelService) {
        this.storeLevelRepository = storeLevelRepository;
        this.storeLevelService = storeLevelService;
    }

    @GetMapping("level/list")
    public List<StoreLevel> getAllLevel(){return storeLevelRepository.findAll();}

    @GetMapping("level/{id}")
    public ResponseEntity<StoreLevel> getLevelById(@PathVariable int id){
        StoreLevel level = storeLevelRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("la magasin n'existe pas pour l'id:" +id));
        return ResponseEntity.ok(level);
    }

    @PostMapping("level/create/column/{id}")
    public ResponseEntity<StoreLevel> createStoreLvl(@RequestBody StoreLevelDTO storeLevelDTO, @PathVariable int id){
        return new ResponseEntity<>(storeLevelService.createStoreLvl(storeLevelDTO,id), HttpStatus.CREATED);
    }

    @PutMapping("level/update/level/{levId}/column/{colId}")
    public ResponseEntity<StoreLevel> updateStoreLvl(@RequestBody StoreLevelDTO storeLevelDTO, @PathVariable int levId, @PathVariable int colId){
        return new ResponseEntity<>(storeLevelService.updateStoreLvl(storeLevelDTO,levId,colId), HttpStatus.CREATED);
    }

    @DeleteMapping("level/{id}")
    public void deleteStoreLvl(@PathVariable("id") int id){storeLevelService.deleteStoreLvl(id);}

    @GetMapping("level/print")
    public String printPdf(HttpServletResponse response) throws IOException {response.setContentType("application/pdf");return storeLevelService.printPdf(response);}
}
