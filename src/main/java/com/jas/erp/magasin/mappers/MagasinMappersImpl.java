package com.jas.erp.magasin.mappers;

import com.jas.erp.magasin.DTO.MagasinDTO;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Response.MagasinResponse;
import com.jas.erp.magasin.Response.MagasinUpdateResponse;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-06-21T20:13:39+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Amazon.com Inc.)"
)
@Component
public class MagasinMappersImpl implements MagasinMappers {

    @Override
    public Magasin mapToEntity(MagasinDTO magasinDTO) {
        if ( magasinDTO == null ) {
            return null;
        }

        Magasin magasin = new Magasin();

        magasin.setId( magasinDTO.getId() );
        magasin.setCode( magasinDTO.getCode() );
        magasin.setNom( magasinDTO.getNom() );
        magasin.setManager( magasinDTO.getManager() );
        magasin.setLocation( magasinDTO.getLocation() );

        return magasin;
    }

    @Override
    public MagasinResponse mapToResponse(Magasin magasin) {
        if ( magasin == null ) {
            return null;
        }

        MagasinResponse magasinResponse = new MagasinResponse();

        magasinResponse.setCode( magasin.getCode() );
        magasinResponse.setNom( magasin.getNom() );
        magasinResponse.setManager( magasin.getManager() );
        magasinResponse.setLocation( magasin.getLocation() );
        magasinResponse.setDateCreation( magasin.getDateCreation() );
        magasinResponse.setLastUpdate( magasin.getLastUpdate() );
        magasinResponse.setId( magasin.getId() );

        return magasinResponse;
    }

    @Override
    public MagasinUpdateResponse mapToUpdateResponse(Magasin magasin) {
        if ( magasin == null ) {
            return null;
        }

        MagasinUpdateResponse magasinUpdateResponse = new MagasinUpdateResponse();

        magasinUpdateResponse.setId( magasin.getId() );
        magasinUpdateResponse.setCode( magasin.getCode() );
        magasinUpdateResponse.setNom( magasin.getNom() );
        magasinUpdateResponse.setManager( magasin.getManager() );
        magasinUpdateResponse.setLocation( magasin.getLocation() );
        magasinUpdateResponse.setDateCreation( magasin.getDateCreation() );
        magasinUpdateResponse.setLastUpdate( magasin.getLastUpdate() );

        return magasinUpdateResponse;
    }
}
