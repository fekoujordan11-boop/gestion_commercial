package com.gestion_commerciale.gestion_produit.Assembler;

import com.gestion_commerciale.gestion_produit.DTOS.CatPropertiesDTO;
import com.gestion_commerciale.gestion_produit.Models.Cat_properties;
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
