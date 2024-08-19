package com.jas.erp.base.mapper;

import com.jas.erp.base.controller.UserServiceCaller;
import com.jas.erp.base.dto.BaseCompanyDto;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.base.response.BaseCompanyResponse;
import com.jas.erp.base.response.UserResponse;
import lombok.AllArgsConstructor;
import org.apache.commons.lang.Validate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@AllArgsConstructor
public class BaseCompanyMapperImpl implements BaseCompanyMapper{
    
    private final UserServiceCaller userServiceCaller;
    @Override
    public BaseCompany mapToDto(BaseCompanyDto baseCompanyDto) {
        if ( baseCompanyDto == null ) {
            return null;
        }

        BaseCompany baseCompany = new BaseCompany();
        baseCompany.setTaxPayerNumber( baseCompanyDto.getTaxPayerNumber() );
        baseCompany.setRaisonSocial( baseCompanyDto.getRaisonSocial() );
        baseCompany.setCreationDate( baseCompany.getCreationDate() );
        baseCompany.setLastUpdateDate( baseCompany.getLastUpdateDate() );
        baseCompany.setDefaultTaxes(baseCompanyDto.getDefaultTaxes());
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
        baseCompanyResponse.setDefaultTaxes(baseCompanyDto.getDefaultTaxes());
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
