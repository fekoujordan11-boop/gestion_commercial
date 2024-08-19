package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Response.MoralPersonResponse;
import com.jas.erp.tierce.Response.MoralPersonResponseUpdate;
import com.jas.erp.tierce.model.MoralPerson;
import java.sql.Date;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-08-15T14:33:38+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Amazon.com Inc.)"
)
@Component
public class MoralPersonMappersImpl implements MoralPersonMappers {

    @Override
    public MoralPerson mapToDTO(MoralPersonDTO moralPersonDTO) {
        if ( moralPersonDTO == null ) {
            return null;
        }

        MoralPerson moralPerson = new MoralPerson();

        moralPerson.setId( moralPersonDTO.getId() );
        moralPerson.setTaxPayerNumber( moralPersonDTO.getTaxPayerNumber() );
        moralPerson.setSocialReason( moralPersonDTO.getSocialReason() );
        if ( moralPersonDTO.getCreationDate() != null ) {
            moralPerson.setCreationDate( new Date( moralPersonDTO.getCreationDate().getTime() ) );
        }
        if ( moralPersonDTO.getLastUpdateDate() != null ) {
            moralPerson.setLastUpdateDate( new Date( moralPersonDTO.getLastUpdateDate().getTime() ) );
        }
        moralPerson.setLogo( moralPersonDTO.getLogo() );
        moralPerson.setNui( moralPersonDTO.getNui() );
        moralPerson.setTradeRegister( moralPersonDTO.getTradeRegister() );
        moralPerson.setTva( moralPersonDTO.getTva() );
        moralPerson.setWebsite( moralPersonDTO.getWebsite() );
        moralPerson.setDescription( moralPersonDTO.getDescription() );
        moralPerson.setDevise( moralPersonDTO.getDevise() );
        moralPerson.setCompanyCategory( moralPersonDTO.getCompanyCategory() );
        moralPerson.setCompanyType( moralPersonDTO.getCompanyType() );
        moralPerson.setRegime( moralPersonDTO.getRegime() );

        return moralPerson;
    }

    @Override
    public MoralPerson mapToUpdate(MoralPersonDTO moralPersonDTO, MoralPerson moralPerson) {
        if ( moralPersonDTO == null ) {
            return moralPerson;
        }

        moralPerson.setTaxPayerNumber( moralPersonDTO.getTaxPayerNumber() );
        moralPerson.setSocialReason( moralPersonDTO.getSocialReason() );
        if ( moralPersonDTO.getLastUpdateDate() != null ) {
            moralPerson.setLastUpdateDate( new Date( moralPersonDTO.getLastUpdateDate().getTime() ) );
        }
        else {
            moralPerson.setLastUpdateDate( null );
        }
        moralPerson.setLogo( moralPersonDTO.getLogo() );
        moralPerson.setNui( moralPersonDTO.getNui() );
        moralPerson.setTradeRegister( moralPersonDTO.getTradeRegister() );
        moralPerson.setTva( moralPersonDTO.getTva() );
        moralPerson.setWebsite( moralPersonDTO.getWebsite() );
        moralPerson.setDescription( moralPersonDTO.getDescription() );
        moralPerson.setDevise( moralPersonDTO.getDevise() );
        moralPerson.setCompanyCategory( moralPersonDTO.getCompanyCategory() );
        moralPerson.setCompanyType( moralPersonDTO.getCompanyType() );
        moralPerson.setRegime( moralPersonDTO.getRegime() );

        return moralPerson;
    }

    @Override
    public MoralPersonResponse mapToEntity(MoralPerson moralPerson) {
        if ( moralPerson == null ) {
            return null;
        }

        MoralPersonResponse moralPersonResponse = new MoralPersonResponse();

        if ( moralPerson.getId() != null ) {
            moralPersonResponse.setId( moralPerson.getId() );
        }
        moralPersonResponse.setTaxPayerNumber( moralPerson.getTaxPayerNumber() );
        moralPersonResponse.setSocialReason( moralPerson.getSocialReason() );
        moralPersonResponse.setCreationDate( moralPerson.getCreationDate() );
        moralPersonResponse.setLastUpdateDate( moralPerson.getLastUpdateDate() );
        moralPersonResponse.setLogo( moralPerson.getLogo() );
        moralPersonResponse.setNui( moralPerson.getNui() );
        moralPersonResponse.setTradeRegister( moralPerson.getTradeRegister() );
        moralPersonResponse.setTva( moralPerson.getTva() );
        moralPersonResponse.setWebsite( moralPerson.getWebsite() );
        moralPersonResponse.setDescription( moralPerson.getDescription() );
        moralPersonResponse.setDevise( moralPerson.getDevise() );
        moralPersonResponse.setCompanyCategory( moralPerson.getCompanyCategory() );
        moralPersonResponse.setCompanyType( moralPerson.getCompanyType() );
        moralPersonResponse.setRegime( moralPerson.getRegime() );

        return moralPersonResponse;
    }

    @Override
    public MoralPersonResponseUpdate mapToUpdateResponse(MoralPerson moralPerson) {
        if ( moralPerson == null ) {
            return null;
        }

        MoralPersonResponseUpdate moralPersonResponseUpdate = new MoralPersonResponseUpdate();

        if ( moralPerson.getId() != null ) {
            moralPersonResponseUpdate.setId( moralPerson.getId() );
        }
        moralPersonResponseUpdate.setTaxPayerNumber( moralPerson.getTaxPayerNumber() );
        moralPersonResponseUpdate.setSocialReason( moralPerson.getSocialReason() );
        moralPersonResponseUpdate.setCreationDate( moralPerson.getCreationDate() );
        moralPersonResponseUpdate.setLastUpdateDate( moralPerson.getLastUpdateDate() );
        moralPersonResponseUpdate.setLogo( moralPerson.getLogo() );
        moralPersonResponseUpdate.setNui( moralPerson.getNui() );
        moralPersonResponseUpdate.setTradeRegister( moralPerson.getTradeRegister() );
        moralPersonResponseUpdate.setTva( moralPerson.getTva() );
        moralPersonResponseUpdate.setWebsite( moralPerson.getWebsite() );
        moralPersonResponseUpdate.setDescription( moralPerson.getDescription() );
        moralPersonResponseUpdate.setDevise( moralPerson.getDevise() );
        moralPersonResponseUpdate.setCompanyCategory( moralPerson.getCompanyCategory() );
        moralPersonResponseUpdate.setCompanyType( moralPerson.getCompanyType() );
        moralPersonResponseUpdate.setRegime( moralPerson.getRegime() );

        return moralPersonResponseUpdate;
    }

    @Override
    public MoralPerson mapToResponseUpdate(MoralPersonResponseUpdate moralPersonResponseUpdate) {
        if ( moralPersonResponseUpdate == null ) {
            return null;
        }

        MoralPerson moralPerson = new MoralPerson();

        moralPerson.setId( moralPersonResponseUpdate.getId() );
        moralPerson.setTaxPayerNumber( moralPersonResponseUpdate.getTaxPayerNumber() );
        moralPerson.setSocialReason( moralPersonResponseUpdate.getSocialReason() );
        moralPerson.setCreationDate( moralPersonResponseUpdate.getCreationDate() );
        moralPerson.setLastUpdateDate( moralPersonResponseUpdate.getLastUpdateDate() );
        moralPerson.setLogo( moralPersonResponseUpdate.getLogo() );
        moralPerson.setNui( moralPersonResponseUpdate.getNui() );
        moralPerson.setTradeRegister( moralPersonResponseUpdate.getTradeRegister() );
        moralPerson.setTva( moralPersonResponseUpdate.getTva() );
        moralPerson.setWebsite( moralPersonResponseUpdate.getWebsite() );
        moralPerson.setDescription( moralPersonResponseUpdate.getDescription() );
        moralPerson.setDevise( moralPersonResponseUpdate.getDevise() );
        moralPerson.setCompanyCategory( moralPersonResponseUpdate.getCompanyCategory() );
        moralPerson.setCompanyType( moralPersonResponseUpdate.getCompanyType() );
        moralPerson.setRegime( moralPersonResponseUpdate.getRegime() );

        return moralPerson;
    }

    @Override
    public MoralPerson mapToResponse(MoralPersonResponse moralPersonResponse) {
        if ( moralPersonResponse == null ) {
            return null;
        }

        MoralPerson moralPerson = new MoralPerson();

        moralPerson.setId( moralPersonResponse.getId() );
        moralPerson.setTaxPayerNumber( moralPersonResponse.getTaxPayerNumber() );
        moralPerson.setSocialReason( moralPersonResponse.getSocialReason() );
        moralPerson.setCreationDate( moralPersonResponse.getCreationDate() );
        moralPerson.setLastUpdateDate( moralPersonResponse.getLastUpdateDate() );
        moralPerson.setLogo( moralPersonResponse.getLogo() );
        moralPerson.setNui( moralPersonResponse.getNui() );
        moralPerson.setTradeRegister( moralPersonResponse.getTradeRegister() );
        moralPerson.setTva( moralPersonResponse.getTva() );
        moralPerson.setWebsite( moralPersonResponse.getWebsite() );
        moralPerson.setDescription( moralPersonResponse.getDescription() );
        moralPerson.setDevise( moralPersonResponse.getDevise() );
        moralPerson.setCompanyCategory( moralPersonResponse.getCompanyCategory() );
        moralPerson.setCompanyType( moralPersonResponse.getCompanyType() );
        moralPerson.setRegime( moralPersonResponse.getRegime() );

        return moralPerson;
    }
}
