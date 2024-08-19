package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.tierce.DTO.SalesRepresentativesDTO;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.Mappers.SalesRepresentativesMappers;
import com.jas.erp.tierce.Repository.SalesreprentativesRepo;
import com.jas.erp.tierce.Response.SalesRepresentativesResponse;
import com.jas.erp.tierce.Response.SalesRepresentativesResponseUpdate;
import com.jas.erp.tierce.Service.SalesRepresentativesService;
import com.jas.erp.tierce.model.SalesRepresentatives;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.EntityNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import static com.jas.erp.tierce.Enums.Statuts.DISABLE;

@Service
@AllArgsConstructor
public class SalesRepresentativesImpl implements SalesRepresentativesService {

   private final SalesreprentativesRepo salesreprentativesRepo;

   private final SalesRepresentativesMappers salesRepresentativesMappers;


    @Override
    public SalesRepresentatives create(SalesRepresentativesDTO salesRepresentativesDTO){
        SalesRepresentatives salesRepresentatives = salesRepresentativesMappers.mapToDTO(salesRepresentativesDTO);
        salesRepresentatives.setReference(generateRef());
        salesRepresentatives.setStatus(DISABLE);
        return salesreprentativesRepo.save(salesRepresentatives);
    }

    @Override
    public SalesRepresentatives update(SalesRepresentativesDTO salesRepresentativesDTO, long id) {
        SalesRepresentatives salesRepresentatives = findById(id);
        salesRepresentativesMappers.mapToUpdate(salesRepresentativesDTO,salesRepresentatives);
        return salesreprentativesRepo.save(salesRepresentatives);
    }

    @Override
    public void delete(long id) {salesreprentativesRepo.deleteById(id);}

    @Override
    public SalesRepresentativesResponse getSaleById(Long id) {
        SalesRepresentatives salesRepresentatives = findById(id);
        return salesRepresentativesMappers.mapToResponse(salesRepresentatives);
    }


    @Override
    public List<SalesRepresentativesResponse> getAllSales() {
        List<SalesRepresentatives> salesRepresentatives = salesreprentativesRepo.findAll();
        return salesRepresentatives.stream().map(salesRepresentativesMappers::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public SalesRepresentativesResponseUpdate updateStatus(SalesRepresentativesDTO salesRepresentativesDTO, long id) {
        SalesRepresentatives salesRepresentatives = findById(id);
        salesRepresentatives.setStatus(salesRepresentativesDTO.getStatus());
        salesreprentativesRepo.save(salesRepresentatives);
        return salesRepresentativesMappers.mapToResponseUpdate(salesRepresentatives);
    }

    private SalesRepresentatives findById(Long id){return salesreprentativesRepo.findById(id).orElseThrow(() -> new ApiRequestException("sales not found"));}


    public String generateRef(){
        long lastId;
        if (salesreprentativesRepo.lastId() == null) {
            lastId = 1;
        } else {
            lastId = salesreprentativesRepo.lastId() +1;
        }
        return String.format("%05d", lastId);
    }
}
