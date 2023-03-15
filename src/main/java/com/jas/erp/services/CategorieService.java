package com.jas.erp.services;

import com.jas.erp.dto.CategorieDTO;
import com.jas.erp.models.Category;
import java.util.List;
import java.util.Optional;

public interface CategorieService {

    Category createCat(CategorieDTO categorieDTO);
    Category Update(CategorieDTO categorieDTO);
    Optional<Category> getCat(Long id);
    List<Category> AllCat();
    void delete(Long cat_id);


}
