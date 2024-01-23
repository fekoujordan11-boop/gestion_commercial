package com.jas.erp.base.mapper;

import com.jas.erp.base.dto.BaseCompanyDto;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.base.response.BaseCompanyResponse;
import org.springframework.stereotype.Component;

@Component
public class BaseCompanyMapperImpl implements BaseCompanyMapper{

    @Override
    public BaseCompany mapToDto(BaseCompanyDto baseCompanyDto) {
        if ( baseCompanyDto == null ) {
            return null;
        }

        BaseCompany baseCompany = new BaseCompany();

        baseCompany.setTaxPayerNumber( baseCompanyDto.getTaxPayerNumber() );
        baseCompany.setRaisonSocial( baseCompanyDto.getRaisonSocial() );
        baseCompany.setCreationDate( baseCompanyDto.getCreationDate() );
        baseCompany.setLastUpdateDate( baseCompanyDto.getLastUpdateDate() );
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
    public BaseCompanyResponse mapToResponse(BaseCompanyDto baseCompanyDto) {
        if ( baseCompanyDto == null ) {
            return null;
        }

        BaseCompanyResponse baseCompanyResponse = new BaseCompanyResponse();

        baseCompanyResponse.setTaxPayerNumber( baseCompanyDto.getTaxPayerNumber() );
        baseCompanyResponse.setRaisonSocial( baseCompanyDto.getRaisonSocial() );
        baseCompanyResponse.setCreationDate( baseCompanyDto.getCreationDate() );
        baseCompanyResponse.setLastUpdateDate( baseCompanyDto.getLastUpdateDate() );
        baseCompanyResponse.setNUI( baseCompanyDto.getNUI() );
        baseCompanyResponse.setTradeRegister( baseCompanyDto.getTradeRegister() );
        baseCompanyResponse.setTva( baseCompanyDto.getTva() );
        baseCompanyResponse.setWebsite( baseCompanyDto.getWebsite() );
        baseCompanyResponse.setDescription( baseCompanyDto.getDescription() );
        baseCompanyResponse.setDevise( baseCompanyDto.getDevise() );
        baseCompanyResponse.setCompanyCategory( baseCompanyDto.getCompanyCategory() );
        baseCompanyResponse.setCompanyType( baseCompanyDto.getCompanyType() );
        baseCompanyResponse.setRegime( baseCompanyDto.getRegime() );
        baseCompanyResponse.setStatus( baseCompanyDto.getStatus() );

        return baseCompanyResponse;
    }
}
