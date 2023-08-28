package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.model.MoralPerson;

import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-08-29T03:57:31+1400",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.5 (Amazon.com Inc.)"
)
public class MoralPersonMapperImpl implements MoralPersonMapper {

    @Override
    public MoralPerson mapToMoralPersonDTO(MoralPersonDTO moralPersonDTO) {
        if ( moralPersonDTO == null ) {
            return null;
        }

        MoralPerson moralPerson = new MoralPerson();

        moralPerson.setId( moralPersonDTO.getId() );
        moralPerson.setTaxPayerNumber( moralPersonDTO.getTaxPayerNumber() );
        moralPerson.setRaisonSocial( moralPersonDTO.getRaisonSocial() );
        moralPerson.setCreationDate( moralPersonDTO.getCreationDate() );
        moralPerson.setLastUpdateDate( moralPersonDTO.getLastUpdateDate() );
        moralPerson.setLogo( moralPersonDTO.getLogo() );
        moralPerson.setTradeRegister( moralPersonDTO.getTradeRegister() );
        moralPerson.setTva( moralPersonDTO.getTva() );
        moralPerson.setWebsite( moralPersonDTO.getWebsite() );
        moralPerson.setDescription( moralPersonDTO.getDescription() );
        moralPerson.setCompanyCategory( moralPersonDTO.getCompanyCategory() );
        moralPerson.setCompanyType( moralPersonDTO.getCompanyType() );
        moralPerson.setRegime( moralPersonDTO.getRegime() );
        moralPerson.setStatus( moralPersonDTO.getStatus() );

        return moralPerson;
    }

    @Override
    public MoralPersonDTO mapToMoralPerson(MoralPerson moralPerson) {
        if ( moralPerson == null ) {
            return null;
        }

        MoralPersonDTO moralPersonDTO = new MoralPersonDTO();

        moralPersonDTO.setId( moralPerson.getId() );
        moralPersonDTO.setTaxPayerNumber( moralPerson.getTaxPayerNumber() );
        moralPersonDTO.setRaisonSocial( moralPerson.getRaisonSocial() );
        moralPersonDTO.setCreationDate( moralPerson.getCreationDate() );
        moralPersonDTO.setLastUpdateDate( moralPerson.getLastUpdateDate() );
        moralPersonDTO.setLogo( moralPerson.getLogo() );
        moralPersonDTO.setTradeRegister( moralPerson.getTradeRegister() );
        moralPersonDTO.setTva( moralPerson.getTva() );
        moralPersonDTO.setWebsite( moralPerson.getWebsite() );
        moralPersonDTO.setDescription( moralPerson.getDescription() );
        moralPersonDTO.setCompanyCategory( moralPerson.getCompanyCategory() );
        moralPersonDTO.setCompanyType( moralPerson.getCompanyType() );
        moralPersonDTO.setRegime( moralPerson.getRegime() );
        moralPersonDTO.setStatus( moralPerson.getStatus() );

        return moralPersonDTO;
    }
}
