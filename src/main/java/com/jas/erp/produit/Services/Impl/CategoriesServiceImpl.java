package com.jas.erp.produit.Services.Impl;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.produit.DTOS.CategorieDTO;
import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Repositories.CategoryRepo;
import com.jas.erp.produit.Response.CategoryResponse;
import com.jas.erp.produit.Response.CategoryUpdateResponse;
import com.jas.erp.produit.Services.CategorieService;
import com.jas.erp.produit.mappers.CategoryMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@AllArgsConstructor
public class CategoriesServiceImpl implements CategorieService {

    private final CategoryRepo categoryRepo;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponse createCat(CategorieDTO categorieDTO) {
        Category category= categoryMapper.mapToEntity(categorieDTO);
        categoryRepo.save(category);

        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setCat_id(category.getCat_id());
        categoryResponse.setDescription(categorieDTO.getDescription());
        categoryResponse.setCid(categorieDTO.getCid());
        categoryResponse.setCreateDate(category.getCreateDate());
        categoryResponse.setLastUpdate(category.getLastUpdate());
        categoryResponse.setName(category.getName());
        return categoryResponse;

    }

    @Override
    public CategoryUpdateResponse Update(CategorieDTO categorieDTO,Long id) {
        Category category = categoryRepo.findById(id).orElseThrow(()-> new ApiRequestException("category not found"));
        category.setName(categorieDTO.getName());
        category.setCid(categorieDTO.getCid());
        category.setDescription(categorieDTO.getDescription());
        categoryRepo.save(category);
        CategoryUpdateResponse categoryUpdateResponse=  new CategoryUpdateResponse();
        categoryUpdateResponse.setCreateDate(category.getCreateDate());
        categoryUpdateResponse.setLastUpdate(category.getLastUpdate());
        categoryUpdateResponse.setName(category.getName());
        return categoryUpdateResponse;
    }

    public Optional<Category> getCat(Long id) {
        return categoryRepo.findById(id);
    }

    @Override
    public List<Category> AllCat() {
        return categoryRepo.findAll();
    }

    @Override
    public void delete(Long cat_id) {
     categoryRepo.deleteById(cat_id);
    }
}
