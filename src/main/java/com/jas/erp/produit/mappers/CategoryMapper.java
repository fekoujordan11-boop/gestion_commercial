package com.jas.erp.produit.mappers;

import com.jas.erp.produit.DTOS.CategorieDTO;
import com.jas.erp.produit.Models.Category;
import org.mapstruct.Mapper;

@Mapper
public interface CategoryMapper {
    Category mapToDTO (CategorieDTO categorieDTO);
    CategorieDTO mapToModel(Category category);
}
