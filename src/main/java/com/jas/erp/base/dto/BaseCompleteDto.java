package com.jas.erp.base.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseCompleteDto {
    //DTO de base company
    private BaseCompanyDto baseCompanyDto;
    private Long typeLicenseId;
}
