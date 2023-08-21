package com.jas.erp.magasin.Controller;


import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.magasin.DTO.StoreColumnDTO;
import com.jas.erp.magasin.Entity.StoreColumn;
import com.jas.erp.magasin.Repository.StoreColumnRepository;
import com.jas.erp.magasin.Service.StoreColumnService;
import com.jas.erp.magasin.Specification.StoreColumnSpec;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class StoreColumnController {
    private final StoreColumnRepository storeColumnRepository;
    private final StoreColumnService storeColumnService;

    @GetMapping("stCol/list")
    public List<StoreColumn> getAllStoreCol(){return storeColumnRepository.findAll();}

    @GetMapping("stCol/{id}")
    public ResponseEntity<StoreColumn> getStoreColById(@PathVariable int id){
        StoreColumn stcol = storeColumnRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("la section n'existe pas pour l'id:" +id));
        return ResponseEntity.ok(stcol);
    }

    @PostMapping("stCol/create/sec/{id}")
    public ResponseEntity<StoreColumn> createsCol(@RequestBody StoreColumnDTO storeColumnDTO, @PathVariable int id){
        return new ResponseEntity<>(storeColumnService.createsCol(storeColumnDTO,id), HttpStatus.CREATED);
    }

    @PutMapping("stCol/update/col/{colId}/sec/{secId}")
    public ResponseEntity<StoreColumn> updatesCol(@RequestBody StoreColumnDTO storeColumnDTO, @PathVariable int colId, @PathVariable int secId){
        return new ResponseEntity<>(storeColumnService.updatesCol(storeColumnDTO,colId,secId), HttpStatus.CREATED);
    }

    @DeleteMapping("stCol/{id}")
    public void deletesCol(@PathVariable("id") int id){storeColumnService.deletesCol(id);}

    @GetMapping("stCol/search")
    public List<StoreColumn> searchSection(@RequestParam(value = "description", required = false) String col_description) {
        Specification<StoreColumn> specification = Specification.where(StoreColumnSpec.hasDescription(col_description));
        return storeColumnRepository.findAll(specification);
    }
}
