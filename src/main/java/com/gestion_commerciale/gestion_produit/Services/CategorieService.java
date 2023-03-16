package com.gestion_commerciale.gestion_produit.Services;

import com.gestion_commerciale.gestion_produit.DTOS.CategorieDTO;
import com.gestion_commerciale.gestion_produit.Models.Category;
import java.util.List;
import java.util.Optional;

public interface CategorieService {

    Category createCat(CategorieDTO categorieDTO);
    Category Update(CategorieDTO categorieDTO);
    Optional<Category> getCat(Long id);
    List<Category> AllCat();
    void delete(Long cat_id);


}
