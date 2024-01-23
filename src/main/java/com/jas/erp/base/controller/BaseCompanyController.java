package com.jas.erp.base.controller;

import com.jas.erp.base.dto.BaseCompanyDto;
import com.jas.erp.base.mapper.BaseCompanyMapper;
import com.jas.erp.base.response.BaseCompanyResponse;
import com.jas.erp.base.service.BaseCompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/kyria")
public class BaseCompanyController {

    private final BaseCompanyService baseCompanyService;

    @PreAuthorize("hasRole('Admin')")
    @PostMapping(value={"/createBase"}/*,consumes = {MediaType.MULTIPART_FORM_DATA_VALUE}*/)
    public BaseCompanyResponse createBase(@RequestBody BaseCompanyDto baseCompanyDto) throws IOException {
        return baseCompanyService.createBase(baseCompanyDto );
    }

}
