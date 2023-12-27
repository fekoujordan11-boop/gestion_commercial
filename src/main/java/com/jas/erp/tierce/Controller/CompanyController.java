package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.CompanyDTO;
import com.jas.erp.tierce.DTO.CompanyResponse;
import com.jas.erp.tierce.Service.CompanyService;
import com.jas.erp.tierce.Utils.ListCompanyPerson;
import com.jas.erp.tierce.model.Person;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/kyria")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @PostMapping(value = {"/company/add"})
    public ResponseEntity<CompanyResponse> addCompany(@RequestPart CompanyDTO companyDTO, @RequestPart MultipartFile logo) throws IOException {
        return new ResponseEntity<>(companyService.addCompany(companyDTO,logo), HttpStatus.CREATED);
    }

    @GetMapping("/company/person/all")
    public List<Person> personByCompany(){return companyService.personByCompany();}
}
