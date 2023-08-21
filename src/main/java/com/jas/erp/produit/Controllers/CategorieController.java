package com.jas.erp.produit.Controllers;

import com.jas.erp.produit.DTOS.CategorieDTO;
import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Repositories.CategoriesRepo;
import com.jas.erp.produit.Services.CategorieService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class CategorieController {
    private final CategorieService categorieService;

    private final CategoriesRepo categorieRepo;

    @PostMapping("/cat/create")
    public ResponseEntity<Category> createCat(@RequestBody CategorieDTO categorieDTO){
        return new ResponseEntity<>(categorieService.createCat(categorieDTO), HttpStatus.CREATED);
    }

    @GetMapping("/cat/{id}")
    public Optional<Category> getCat(@PathVariable Long id){
        return categorieService.getCat(id);
    }

    @GetMapping("/cat/all")
    public List<Category> getCat(){
        return categorieService.AllCat();
    }

    @PutMapping("/cat/update")
    public ResponseEntity<Category> updateCat(@RequestBody CategorieDTO categorieDTO){
        return new ResponseEntity<>(categorieService.Update(categorieDTO), HttpStatus.CREATED);
    }

    @DeleteMapping("/cat/del/{id}")
    public void delete(@PathVariable Long cat_id){
        categorieService.delete(cat_id);
    }

//    @GetMapping("/getdetails/{cat_id}")
//    public List<ResultprocatDTO> getDetails(@PathVariable Long cat_id){
//      return   categorieRepo.getDetails(cat_id);
//    }
}
