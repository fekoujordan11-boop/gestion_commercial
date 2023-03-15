package com.jas.erp.assembler;

import com.jas.erp.dto.CatPropertiesDTO;
import com.jas.erp.models.Cat_properties;


public interface CategoryDtoAssembler {
    public CatPropertiesDTO buildPropertyDto(Cat_properties catproperties);
}
