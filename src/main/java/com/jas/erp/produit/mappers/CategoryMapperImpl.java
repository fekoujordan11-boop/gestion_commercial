package com.jas.erp.produit.mappers;

import com.jas.erp.produit.DTOS.CategorieDTO;
import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Response.CategoryResponse;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public Category mapToEntity(CategorieDTO categorieDTO) {
        if ( categorieDTO == null ) {
            return null;
        }

        Category category = new Category();

        category.setCat_id( categorieDTO.getCat_id() );
        category.setCid( categorieDTO.getCid() );
        category.setDescription( categorieDTO.getDescription() );
        category.setCreateDate( categorieDTO.getCreateDate() );
        category.setLastUpdate( categorieDTO.getLastUpdate() );
        category.setName( categorieDTO.getName() );

        return category;
    }

    @Override
    public CategoryResponse mapToDTO(CategorieDTO categorieDTO) {
        if ( categorieDTO == null ) {
            return null;
        }

        CategoryResponse categoryResponse = new CategoryResponse();

        categoryResponse.setCid( categorieDTO.getCid() );
        categoryResponse.setCreateDate( categorieDTO.getCreateDate() );
        categoryResponse.setLastUpdate( categorieDTO.getLastUpdate() );
        categoryResponse.setName( categorieDTO.getName() );

        return categoryResponse;
    }

    @Override
    public CategorieDTO mapToResponse(CategoryResponse categoryResponse) {
        if ( categoryResponse == null ) {
            return null;
        }

        CategorieDTO categorieDTO = new CategorieDTO();

        categorieDTO.setCid( categoryResponse.getCid() );
        categorieDTO.setCreateDate( categoryResponse.getCreateDate() );
        categorieDTO.setLastUpdate( categoryResponse.getLastUpdate() );
        categorieDTO.setName( categoryResponse.getName() );

        return categorieDTO;
    }

    @Override
    public CategoryResponse toResponse(Category category) {
        CategoryResponse response = new CategoryResponse();
        response.setCat_id(category.getCat_id());
        response.setCid(category.getCid());
        response.setDescription(category.getDescription());
        response.setCreateDate(category.getCreateDate());
        response.setLastUpdate(category.getLastUpdate());
        response.setName(category.getName());
        // Autres mappings si nécessaire
        return response;
    }
}

