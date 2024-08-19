package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Enums.*;
import com.jas.erp.tierce.Mappers.MoralPersonMappers;
import com.jas.erp.tierce.Repository.MoralPersonRepo;

import com.jas.erp.tierce.Response.MoralPersonResponse;
import com.jas.erp.tierce.Response.MoralPersonResponseUpdate;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.EntityNotFoundException;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import static com.jas.erp.tierce.Enums.Regime.*;



@Service
@AllArgsConstructor
public class
MoralPersonImpl implements MoralPersonService {

    private final MoralPersonRepo moralPersonRepo;
    private final MoralPersonMappers moralPersonMappers;

    @Override
    public MoralPerson create(@Valid MoralPersonDTO moralPersonDTO)  {
        MoralPerson moralPerson = moralPersonMappers.mapToDTO(moralPersonDTO);
        setRegime(moralPersonDTO,moralPerson);
        return moralPersonRepo.save(moralPerson);
    }

    @Override
    public MoralPerson update(MoralPersonDTO moralPersonDTO, long id){
        MoralPerson moralPerson = findById(id);
        moralPersonMappers.mapToUpdate(moralPersonDTO,moralPerson);
        setRegime(moralPersonDTO,moralPerson);
        return moralPersonRepo.save(moralPerson);
    }

    private void setRegime(MoralPersonDTO moralPersonDTO, MoralPerson moralPerson){
        if (moralPersonDTO.getRegime() == SIMPLIFIE || moralPersonDTO.getRegime() == IMPOT_LIBERATOIRE){
            moralPerson.setTva(0);
        }else if (moralPersonDTO.getRegime() == REEL){
            moralPerson.setTva(moralPersonDTO.getTva());
        }
    }

    private MoralPerson findById(long id){return moralPersonRepo.findById(id).orElseThrow(() -> new ApiRequestException(""));}

    @Override
    public void delete(long id) {moralPersonRepo.deleteById(id);}

    @Override
    public List<MoralPersonResponse> liste() {
        List<MoralPerson> moralPersonList = moralPersonRepo.findAll();
        return moralPersonList.stream().map(moralPersonMappers::mapToEntity).collect(Collectors.toList());
    }


}
