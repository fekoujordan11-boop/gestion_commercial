package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.Response.SalesRepresentativesResponse;
import com.jas.erp.tierce.Response.SalesRepresentativesResponseUpdate;
import com.jas.erp.tierce.model.SalesRepresentatives;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


public interface SalesRepresentativesMappers {

    SalesRepresentatives mapToDTO(SalesRepresentativesDTO salesRepresentativesDTO);
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    SalesRepresentatives mapToUpdate(SalesRepresentativesDTO salesRepresentativesDTO, @MappingTarget SalesRepresentatives salesRepresentatives);

    SalesRepresentativesResponse mapToResponse(SalesRepresentatives salesRepresentatives);

    SalesRepresentativesResponseUpdate mapToResponseUpdate(SalesRepresentatives salesRepresentatives);

    SalesRepresentatives mapToResponseEntity(SalesRepresentativesResponse salesRepresentativesResponse);
}
