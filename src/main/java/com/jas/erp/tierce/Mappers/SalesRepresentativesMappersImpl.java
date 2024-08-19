package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.Response.SalesRepresentativesResponse;
import com.jas.erp.tierce.Response.SalesRepresentativesResponseUpdate;
import com.jas.erp.tierce.model.SalesRepresentatives;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-08-15T14:33:38+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Amazon.com Inc.)"
)
@Component
public class SalesRepresentativesMappersImpl implements SalesRepresentativesMappers {

    @Override
    public SalesRepresentatives mapToDTO(SalesRepresentativesDTO salesRepresentativesDTO) {
        if ( salesRepresentativesDTO == null ) {
            return null;
        }

        SalesRepresentatives salesRepresentatives = new SalesRepresentatives();

        salesRepresentatives.setId( salesRepresentativesDTO.getId() );
        salesRepresentatives.setCommissionRate( salesRepresentativesDTO.getCommissionRate() );
        salesRepresentatives.setDescription( salesRepresentativesDTO.getDescription() );
        salesRepresentatives.setIdCardFile( salesRepresentativesDTO.getIdCardFile() );
        salesRepresentatives.setStatus( salesRepresentativesDTO.getStatus() );

        return salesRepresentatives;
    }

    @Override
    public SalesRepresentatives mapToUpdate(SalesRepresentativesDTO salesRepresentativesDTO, SalesRepresentatives salesRepresentatives) {
        if ( salesRepresentativesDTO == null ) {
            return salesRepresentatives;
        }

        salesRepresentatives.setCommissionRate( salesRepresentativesDTO.getCommissionRate() );
        salesRepresentatives.setDescription( salesRepresentativesDTO.getDescription() );
        salesRepresentatives.setIdCardFile( salesRepresentativesDTO.getIdCardFile() );

        return salesRepresentatives;
    }

    @Override
    public SalesRepresentativesResponse mapToResponse(SalesRepresentatives salesRepresentatives) {
        if ( salesRepresentatives == null ) {
            return null;
        }

        SalesRepresentativesResponse salesRepresentativesResponse = new SalesRepresentativesResponse();

        salesRepresentativesResponse.setId( salesRepresentatives.getId() );
        salesRepresentativesResponse.setCommissionRate( salesRepresentatives.getCommissionRate() );
        salesRepresentativesResponse.setDescription( salesRepresentatives.getDescription() );
        salesRepresentativesResponse.setIdCardFile( salesRepresentatives.getIdCardFile() );
        salesRepresentativesResponse.setReference( salesRepresentatives.getReference() );
        salesRepresentativesResponse.setStatus( salesRepresentatives.getStatus() );

        return salesRepresentativesResponse;
    }

    @Override
    public SalesRepresentativesResponseUpdate mapToResponseUpdate(SalesRepresentatives salesRepresentatives) {
        if ( salesRepresentatives == null ) {
            return null;
        }

        SalesRepresentativesResponseUpdate salesRepresentativesResponseUpdate = new SalesRepresentativesResponseUpdate();

        salesRepresentativesResponseUpdate.setId( salesRepresentatives.getId() );
        salesRepresentativesResponseUpdate.setCommissionRate( salesRepresentatives.getCommissionRate() );
        salesRepresentativesResponseUpdate.setDescription( salesRepresentatives.getDescription() );
        salesRepresentativesResponseUpdate.setIdCardFile( salesRepresentatives.getIdCardFile() );
        salesRepresentativesResponseUpdate.setReference( salesRepresentatives.getReference() );
        salesRepresentativesResponseUpdate.setStatus( salesRepresentatives.getStatus() );

        return salesRepresentativesResponseUpdate;
    }

    @Override
    public SalesRepresentatives mapToResponseEntity(SalesRepresentativesResponse salesRepresentativesResponse) {
        if ( salesRepresentativesResponse == null ) {
            return null;
        }

        SalesRepresentatives salesRepresentatives = new SalesRepresentatives();

        salesRepresentatives.setId( salesRepresentativesResponse.getId() );
        salesRepresentatives.setCommissionRate( salesRepresentativesResponse.getCommissionRate() );
        salesRepresentatives.setDescription( salesRepresentativesResponse.getDescription() );
        salesRepresentatives.setIdCardFile( salesRepresentativesResponse.getIdCardFile() );
        salesRepresentatives.setReference( salesRepresentativesResponse.getReference() );
        salesRepresentatives.setStatus( salesRepresentativesResponse.getStatus() );

        return salesRepresentatives;
    }
}
