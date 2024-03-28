package com.jas.erp.base.mapper;

import com.jas.erp.base.dto.BaseCompanyDto;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.base.response.BaseCompanyResponse;


public interface BaseCompanyMapper {
    BaseCompany mapToDto (BaseCompanyDto baseCompanyDto);
    //methode pour cree une company
    BaseCompanyResponse mapToResponse(BaseCompany baseCompany);
}
