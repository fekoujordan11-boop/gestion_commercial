package com.jas.erp.base.service;

import com.jas.erp.base.dto.BaseCompanyDto;
import com.jas.erp.base.dto.BaseCompleteDto;
import com.jas.erp.base.response.BaseCompanyResponse;
import com.jas.erp.base.response.BaseCompleteResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface BaseCompanyService {
    BaseCompanyResponse createBase(BaseCompanyDto baseCompanyDto, MultipartFile file) throws IOException;


    BaseCompleteResponse createNewCompany(BaseCompleteDto baseCompleteDto, MultipartFile file) throws IOException;
}
