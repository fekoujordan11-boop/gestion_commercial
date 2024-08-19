package com.jas.erp.produit.Controllers;

import com.jas.erp.produit.DTOS.CategorieDTO;
import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Response.CategoryResponse;
import com.jas.erp.produit.Response.CategoryUpdateResponse;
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
public class CategoryController {

    private final CategorieService categorieService;

    @PostMapping("/cat/create")
    public CategoryResponse createCat(@RequestBody CategorieDTO categorieDTO){
        return categorieService.createCat(categorieDTO);
    }

    @GetMapping("/cat/{id}")
    public Optional<Category> getCatById(@PathVariable Long id){
        return categorieService.getCat(id);
    }

    @GetMapping("/cat/all")
    public List<Category> getAllCat(){
        return categorieService.AllCat();
    }

    @PutMapping("/cat/update/{id}")
    public ResponseEntity<CategoryUpdateResponse> updateCat(@RequestBody CategorieDTO categorieDTO, @PathVariable Long id){
        return new ResponseEntity<>(categorieService.Update(categorieDTO,id), HttpStatus.CREATED);
    }

    @DeleteMapping("/cat/del/{cat_id}")
    public void delete(@PathVariable Long cat_id){
        categorieService.delete(cat_id);
    }
}
