package com.jas.erp.produit.Assembler;

import com.jas.erp.produit.DTOS.CatPropertiesDTO;
import com.jas.erp.produit.Models.Cat_properties;
import org.springframework.stereotype.Service;

@Service
public class CategorieDtoAssemblerImpl implements CategoryDtoAssembler{
    @Override
    public CatPropertiesDTO buildPropertyDto(Cat_properties catproperties) {
        CatPropertiesDTO catPropertiesDTO = new CatPropertiesDTO();
        catPropertiesDTO.setColor(catproperties.getColor());
        catPropertiesDTO.setMark(catproperties.getMark());
        catPropertiesDTO.setName(catproperties.getName());
        catPropertiesDTO.setRange(catproperties.getRange());
       // catPropertiesDTO.setKey(catproperties.getCategory().getKey());
        return catPropertiesDTO;
    }
}
