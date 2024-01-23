package com.jas.erp.base.service.impl;

import com.jas.erp.base.dto.BaseCompanyDto;
import com.jas.erp.base.mapper.BaseCompanyMapper;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.base.repository.BaseCompanyRepo;
import com.jas.erp.base.response.BaseCompanyResponse;
import com.jas.erp.base.service.BaseCompanyService;
import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.produit.Services.Impl.StorageService;
import com.jas.erp.tierce.Service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor

public class BaseCompanyServiceImpl implements BaseCompanyService {

    private final BaseCompanyRepo baseCompanyRepo;
    private final PersonService personService;
    private final BaseCompanyMapper baseCompanyMapper;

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
           BaseCompanyResponse baseCompanyResponse = baseCompanyMapper.mapToResponse(baseCompanyDto);
           return baseCompanyResponse;
       }
    }
}
