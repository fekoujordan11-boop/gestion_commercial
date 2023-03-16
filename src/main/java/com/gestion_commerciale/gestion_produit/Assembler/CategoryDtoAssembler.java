package com.gestion_commerciale.gestion_produit.Assembler;

import com.gestion_commerciale.gestion_produit.DTOS.CatPropertiesDTO;
import com.gestion_commerciale.gestion_produit.Models.Cat_properties;


public interface CategoryDtoAssembler {
    public CatPropertiesDTO buildPropertyDto(Cat_properties catproperties);
}
