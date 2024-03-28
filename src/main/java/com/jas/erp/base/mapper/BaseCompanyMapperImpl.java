package com.jas.erp.base.mapper;

import com.jas.erp.base.dto.BaseCompanyDto;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.base.response.BaseCompanyResponse;
import org.springframework.stereotype.Component;

@Component
public class BaseCompanyMapperImpl implements BaseCompanyMapper{
//Implementation du mappers
    @Override
    public BaseCompany mapToDto(BaseCompanyDto baseCompanyDto) {
        if ( baseCompanyDto == null ) {
            return null;
        }

        BaseCompany baseCompany = new BaseCompany();

        baseCompany.setTaxPayerNumber( baseCompanyDto.getTaxPayerNumber() );
        baseCompany.setRaisonSocial( baseCompanyDto.getRaisonSocial() );
        baseCompany.setNUI( baseCompanyDto.getNUI() );
        baseCompany.setTradeRegister( baseCompanyDto.getTradeRegister() );
        baseCompany.setTva( baseCompanyDto.getTva() );
        baseCompany.setWebsite( baseCompanyDto.getWebsite() );
        baseCompany.setDescription( baseCompanyDto.getDescription() );
        baseCompany.setDevise( baseCompanyDto.getDevise() );
        baseCompany.setCompanyCategory( baseCompanyDto.getCompanyCategory() );
        baseCompany.setCompanyType( baseCompanyDto.getCompanyType() );
        baseCompany.setRegime( baseCompanyDto.getRegime() );
        baseCompany.setStatus( baseCompanyDto.getStatus() );

        return baseCompany;
    }

    @Override
    public BaseCompanyResponse mapToResponse(BaseCompany baseCompany) {
        if ( baseCompany == null ) {
            return null;
        }

        BaseCompanyResponse baseCompanyResponse = new BaseCompanyResponse();

        baseCompanyResponse.setId(baseCompany.getId());
        baseCompanyResponse.setTaxPayerNumber( baseCompany.getTaxPayerNumber() );
        baseCompanyResponse.setRaisonSocial( baseCompany.getRaisonSocial() );
        baseCompanyResponse.setCreationDate( baseCompany.getCreationDate() );
        baseCompanyResponse.setLastUpdateDate( baseCompany.getLastUpdateDate() );
        baseCompanyResponse.setNUI( baseCompany.getNUI() );
        baseCompanyResponse.setTradeRegister( baseCompany.getTradeRegister() );
        baseCompanyResponse.setTva( baseCompany.getTva() );
        baseCompanyResponse.setWebsite( baseCompany.getWebsite() );
        baseCompanyResponse.setDescription( baseCompany.getDescription() );
        baseCompanyResponse.setDevise( baseCompany.getDevise() );
        baseCompanyResponse.setCompanyCategory( baseCompany.getCompanyCategory() );
        baseCompanyResponse.setCompanyType( baseCompany.getCompanyType() );
        baseCompanyResponse.setRegime( baseCompany.getRegime() );
        baseCompanyResponse.setStatus( baseCompany.getStatus() );
        baseCompanyResponse.setFileRegister(baseCompany.getFileRegister());

        return baseCompanyResponse;
    }
}
