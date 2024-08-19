package com.jas.erp.magasin.mappers;

import com.jas.erp.magasin.DTO.MagasinDTO;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Response.MagasinResponse;
import com.jas.erp.magasin.Response.MagasinUpdateResponse;
import org.mapstruct.Mapper;


public interface MagasinMappers {

    Magasin mapToEntity(MagasinDTO magasinDTO);
    MagasinResponse mapToResponse(Magasin magasin);
    MagasinUpdateResponse mapToUpdateResponse(Magasin magasin);


}
