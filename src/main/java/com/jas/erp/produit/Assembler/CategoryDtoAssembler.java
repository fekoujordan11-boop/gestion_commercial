package com.jas.erp.produit.Assembler;

import com.jas.erp.produit.DTOS.CatPropertiesDTO;
import com.jas.erp.produit.Models.Cat_properties;


public interface CategoryDtoAssembler {
    public CatPropertiesDTO buildPropertyDto(Cat_properties catproperties);
}
