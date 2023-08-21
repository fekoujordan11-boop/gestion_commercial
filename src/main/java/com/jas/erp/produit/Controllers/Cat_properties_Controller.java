package com.jas.erp.produit.Controllers;


import com.jas.erp.produit.DTOS.CatPropertiesDTO;
import com.jas.erp.produit.Models.Cat_properties;
import com.jas.erp.produit.Repositories.CatPropertieRepo;
import com.jas.erp.produit.Services.Cat_properties_Service;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor


public class Cat_properties_Controller {
    private final Cat_properties_Service cat_properties_service;
    private final CatPropertieRepo catPropertieRepo;

    @PostMapping("/prop/create")
    public ResponseEntity<Cat_properties> createPro(@RequestBody CatPropertiesDTO catPropertiesDTO){
        return new ResponseEntity<>(cat_properties_service.createProp(catPropertiesDTO), HttpStatus.CREATED);
    }


    @GetMapping(value = "/prop/{cid}/properties")
    public ResponseEntity<List<CatPropertiesDTO>> getPropertyMap(@PathVariable("cid") String cid) {
        return new ResponseEntity<>(cat_properties_service.findAllPropertiesByCatId(cid), HttpStatus.OK);
    }

}
