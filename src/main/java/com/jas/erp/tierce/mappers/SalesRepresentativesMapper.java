package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.model.SalesRepresentatives;
import org.mapstruct.Mapper;

@Mapper
public interface SalesRepresentativesMapper {
    SalesRepresentatives mapToSaleDTO(SalesRepresentativesDTO salesRepresentativesDTO);
    SalesRepresentativesDTO mapToSale(SalesRepresentatives salesRepresentatives);
}
