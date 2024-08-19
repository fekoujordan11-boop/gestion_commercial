package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.CategorieDTO;
import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Response.CategoryResponse;
import com.jas.erp.produit.Response.CategoryUpdateResponse;

import java.util.List;
import java.util.Optional;

public interface CategorieService {

    CategoryResponse createCat(CategorieDTO categorieDTO);
    CategoryUpdateResponse Update(CategorieDTO categorieDTO,Long id);
    Optional<Category> getCat(Long id);
    List<Category> AllCat();
    void delete(Long cat_id);


}
