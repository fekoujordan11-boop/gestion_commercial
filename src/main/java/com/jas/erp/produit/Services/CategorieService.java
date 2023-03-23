package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.CategorieDTO;
import com.jas.erp.produit.Models.Category;
import java.util.List;
import java.util.Optional;

public interface CategorieService {

    Category createCat(CategorieDTO categorieDTO);
    Category Update(CategorieDTO categorieDTO);
    Optional<Category> getCat(Long id);
    List<Category> AllCat();
    void delete(Long cat_id);


}
