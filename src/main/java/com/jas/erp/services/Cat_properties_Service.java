package com.jas.erp.services;

import com.jas.erp.dto.CatPropertiesDTO;
import com.jas.erp.models.Cat_properties;


import java.util.List;

public interface Cat_properties_Service {

    Cat_properties createProp(CatPropertiesDTO catPropertiesDTO);
    List<CatPropertiesDTO> findAllPropertiesByCatId (String catKey);
}
