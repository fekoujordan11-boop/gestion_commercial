package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.model.SalesRepresentatives;

import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-08-29T03:57:31+1400",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.5 (Amazon.com Inc.)"
)
public class SalesRepresentativesMapperImpl implements SalesRepresentativesMapper {

    @Override
    public SalesRepresentatives mapToSaleDTO(SalesRepresentativesDTO salesRepresentativesDTO) {
        if ( salesRepresentativesDTO == null ) {
            return null;
        }

        SalesRepresentatives salesRepresentatives = new SalesRepresentatives();

        salesRepresentatives.setId( salesRepresentativesDTO.getId() );
        salesRepresentatives.setCommissionRate( salesRepresentativesDTO.getCommissionRate() );
        salesRepresentatives.setDescription( salesRepresentativesDTO.getDescription() );
        salesRepresentatives.setReference( salesRepresentativesDTO.getReference() );
        salesRepresentatives.setStatus( salesRepresentativesDTO.getStatus() );

        return salesRepresentatives;
    }

    @Override
    public SalesRepresentativesDTO mapToSale(SalesRepresentatives salesRepresentatives) {
        if ( salesRepresentatives == null ) {
            return null;
        }

        SalesRepresentativesDTO salesRepresentativesDTO = new SalesRepresentativesDTO();

        salesRepresentativesDTO.setId( salesRepresentatives.getId() );
        salesRepresentativesDTO.setCommissionRate( salesRepresentatives.getCommissionRate() );
        salesRepresentativesDTO.setDescription( salesRepresentatives.getDescription() );
        salesRepresentativesDTO.setReference( salesRepresentatives.getReference() );
        salesRepresentativesDTO.setStatus( salesRepresentatives.getStatus() );

        return salesRepresentativesDTO;
    }
}
