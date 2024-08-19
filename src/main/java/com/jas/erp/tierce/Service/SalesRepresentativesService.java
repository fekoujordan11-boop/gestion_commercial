package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.Response.SalesRepresentativesResponse;
import com.jas.erp.tierce.Response.SalesRepresentativesResponseUpdate;
import com.jas.erp.tierce.model.MoralPerson;
import com.jas.erp.tierce.model.SalesRepresentatives;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface SalesRepresentativesService {

    SalesRepresentatives create(SalesRepresentativesDTO salesRepresentativesDTO);
    SalesRepresentatives update(SalesRepresentativesDTO salesRepresentativesDTO, long id);
    void delete(long id);
    List<SalesRepresentativesResponse> getAllSales();

    SalesRepresentativesResponse getSaleById(Long id);
    SalesRepresentativesResponseUpdate updateStatus(SalesRepresentativesDTO salesRepresentativesDTO, long id);

}
