package com.jas.erp.base.service;

import com.jas.erp.base.dto.BaseCompanyDto;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.base.response.BaseCompanyResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface BaseCompanyService {
    BaseCompanyResponse createBase(BaseCompanyDto baseCompanyDto) throws IOException;
}
