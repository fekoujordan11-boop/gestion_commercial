package com.jas.erp.base.service.impl;

import com.jas.erp.base.controller.UserServiceCaller;
import com.jas.erp.base.dto.BaseCompanyDto;
import com.jas.erp.base.mapper.BaseCompanyMapper;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.base.model.UserEntity;
import com.jas.erp.base.repository.BaseCompanyRepo;
import com.jas.erp.base.response.BaseCompanyResponse;
import com.jas.erp.base.response.UserResponse;
import com.jas.erp.base.service.BaseCompanyService;
import com.jas.erp.exceptions.ApiRequestException;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;

@Service
@RequiredArgsConstructor

public class BaseCompanyServiceImpl implements BaseCompanyService {

    private final BaseCompanyRepo baseCompanyRepo;
    private final UserServiceCaller userServiceCaller;
    private final BaseCompanyMapper baseCompanyMapper;
    private final RestTemplate restTemplate;

    private String authToken;
    @Override
    public BaseCompanyResponse createBase(BaseCompanyDto baseCompanyDto) throws IOException {
       if(baseCompanyRepo.count()>0){
           throw new ApiRequestException("only one parent company can exist");
       }else {


           BaseCompany baseCompany = new BaseCompany();
           baseCompany.setTaxPayerNumber( baseCompanyDto.getTaxPayerNumber() );
           baseCompany.setRaisonSocial( baseCompanyDto.getRaisonSocial() );
           baseCompany.setCreationDate( baseCompanyDto.getCreationDate() );
           baseCompany.setLastUpdateDate( baseCompanyDto.getLastUpdateDate() );;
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
           baseCompanyRepo.save(baseCompany);
           return baseCompanyMapper.mapToResponse(baseCompanyDto);
       }
    }
}
