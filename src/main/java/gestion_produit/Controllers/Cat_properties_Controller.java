package gestion_produit.Controllers;


import gestion_produit.DTOS.CatPropertiesDTO;
import gestion_produit.Models.Cat_properties;
import gestion_produit.Repositories.CatPropertieRepo;
import gestion_produit.Services.Cat_properties_Service;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("prop")
@AllArgsConstructor


public class Cat_properties_Controller {
    private final Cat_properties_Service cat_properties_service;
    private final CatPropertieRepo catPropertieRepo;

    @PostMapping("create")
    public ResponseEntity<Cat_properties> createPro(@RequestBody CatPropertiesDTO catPropertiesDTO){
        return new ResponseEntity<>(cat_properties_service.createProp(catPropertiesDTO), HttpStatus.CREATED);
    }


    @GetMapping(value = "/{cid}/properties")
    public ResponseEntity<List<CatPropertiesDTO>> getPropertyMap(@PathVariable("cid") String cid) {
        return new ResponseEntity<>(cat_properties_service.findAllPropertiesByCatId(cid), HttpStatus.OK);
    }

}
