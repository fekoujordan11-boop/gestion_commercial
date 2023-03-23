package com.jas.erp.produit.Services.Impl;

import com.jas.erp.produit.Assembler.CategoryDtoAssembler;
import com.jas.erp.produit.DTOS.CatPropertiesDTO;
import com.jas.erp.produit.Models.Cat_properties;
import com.jas.erp.produit.Repositories.CatPropertieRepo;
import com.jas.erp.produit.Repositories.CategoriesRepo;
import com.jas.erp.produit.Services.Cat_properties_Service;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class Cat_properties_ServiceImpl implements Cat_properties_Service {
    private final CatPropertieRepo catPropertieRepo;
    private final CategoriesRepo categorieRepo;
    private final CategoryDtoAssembler categoryDtoAssembler;

    @Override
    public Cat_properties createProp(CatPropertiesDTO catPropertiesDTO) {
        Cat_properties cat_properties = new Cat_properties();
        cat_properties.setName(catPropertiesDTO.getName());
        cat_properties.setKey(catPropertiesDTO.getKey());
        cat_properties.setMark(catPropertiesDTO.getMark());
        cat_properties.setColor(catPropertiesDTO.getColor());
        cat_properties.setRange(catPropertiesDTO.getRange());
        cat_properties.setCategory(categorieRepo.findByCid(catPropertiesDTO.getCategory().getCid()));
        catPropertieRepo.save(cat_properties);
        return cat_properties;
    }

    @Override
    public List<CatPropertiesDTO> findAllPropertiesByCatId(String cid) {
        List<CatPropertiesDTO> properties = new ArrayList<>();
        catPropertieRepo.findByCategoryCid(cid).forEach((cat_properties) -> properties.add(categoryDtoAssembler.buildPropertyDto(cat_properties)));
        return properties;
    }




}
