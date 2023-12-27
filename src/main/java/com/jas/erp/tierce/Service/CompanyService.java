package com.jas.erp.tierce.Service;


import com.jas.erp.tierce.DTO.CompanyDTO;
import com.jas.erp.tierce.DTO.CompanyResponse;
import com.jas.erp.tierce.model.Person;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface CompanyService {

    CompanyResponse addCompany(CompanyDTO companyDTO, MultipartFile logo) throws IOException;
    List<Person> personByCompany();
}
