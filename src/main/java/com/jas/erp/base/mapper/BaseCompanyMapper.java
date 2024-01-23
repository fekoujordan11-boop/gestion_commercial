package com.jas.erp.base.mapper;

import com.jas.erp.base.dto.BaseCompanyDto;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.base.response.BaseCompanyResponse;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface BaseCompanyMapper {
    BaseCompany mapToDto (BaseCompanyDto baseCompanyDto);
    BaseCompanyResponse mapToResponse(BaseCompanyDto baseCompanyDto);
}
