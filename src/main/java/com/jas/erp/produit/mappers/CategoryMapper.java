package com.jas.erp.produit.mappers;

import com.jas.erp.produit.DTOS.CategorieDTO;
import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Response.CategoryResponse;


public interface CategoryMapper {

    Category mapToEntity(CategorieDTO categorieDTO);
    CategoryResponse mapToDTO(CategorieDTO categorieDTO);
    CategorieDTO mapToResponse(CategoryResponse categoryResponse);
    CategoryResponse toResponse(Category category);
}
