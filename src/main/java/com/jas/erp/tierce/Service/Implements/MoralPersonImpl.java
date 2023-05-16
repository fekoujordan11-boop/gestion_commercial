package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Repository.MoralPersonRepo;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class MoralPersonImpl implements MoralPersonService {

    private final MoralPersonRepo moralPersonRepo;

    @Override
    public MoralPerson create(MoralPersonDTO moralPersonDTO) {
        return null;
    }

    @Override
    public MoralPerson update(MoralPersonDTO moralPersonDTO) {
        return null;
    }

    @Override
    public void delete(long id) {moralPersonRepo.deleteById(id);}

    @Override
    public List<MoralPerson> liste() {return moralPersonRepo.findAll();}
}
