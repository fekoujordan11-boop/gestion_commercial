package com.gestion_commerciale.gestion_produit.Services.Impl;

import com.gestion_commerciale.gestion_produit.DTOS.CategorieDTO;
import com.gestion_commerciale.gestion_produit.Models.Category;
import com.gestion_commerciale.gestion_produit.Repositories.CategoriesRepo;
import com.gestion_commerciale.gestion_produit.Services.CategorieService;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@AllArgsConstructor
public class CategoriesServiceImpl implements CategorieService {

    private final CategoriesRepo categorieRepo;

    @Override
    public Category createCat(CategorieDTO categorieDTO) {
        Category categorie= new Category();
        categorie.setName(categorieDTO.getName());
        categorie.setCid(categorieDTO.getCid());
        //categorie.setKey(categorieDTO.getKey());
        categorie= categorieRepo.save(categorie);
        categorieRepo.save(categorie);
        return categorie;

    }

    @Override
    public Category Update(CategorieDTO categorieDTO) {
        Category categorie= new Category();
        categorie.setCat_id(categorieDTO.getCat_id());
       // categorie.setKey(categorieDTO.getKey());
        categorie.setCid(categorieDTO.getCid());
        categorie.setName(categorieDTO.getName());
        categorieRepo.save(categorie);
        return categorie;
    }

    public Optional<Category> getCat(Long id) {
        return categorieRepo.findById(id);
    }

    @Override
    public List<Category> AllCat() {
        return categorieRepo.findAll();
    }

    @Override
    public void delete(Long cat_id) {
     categorieRepo.deleteById(cat_id);
    }
}
