package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Enums.Devise;
import com.jas.erp.tierce.Repository.MoralPersonRepo;
import com.jas.erp.tierce.Service.CustomerService;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.Customer;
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

        MoralPerson mp = new MoralPerson();
        return getMoralPerson(moralPersonDTO, mp);
    }

    private MoralPerson getMoralPerson(MoralPersonDTO moralPersonDTO, MoralPerson mp) {
        mp.setAcronym(moralPersonDTO.getAcronym());
        mp.setLogo(moralPersonDTO.getLogo());
        mp.setNUI(moralPersonDTO.getNUI());
        mp.setTaxPayerNumber(moralPersonDTO.getTaxPayerNumber());
        mp.setTradeRegister(moralPersonDTO.getTradeRegister());
        mp.setTva(moralPersonDTO.getTva());
        mp.setWebsite(moralPersonDTO.getWebsite());
        mp.setDescription(moralPersonDTO.getDescription());
        mp.setDevise(Devise.FCFA);
        mp.setCompanyType(moralPersonDTO.getCompanyType());
        mp.setCompanyCategory(moralPersonDTO.getCompanyCategory());
        mp.setStatuts(moralPersonDTO.getStatuts());

        return moralPersonRepo.save(mp);
    }

    @Override
    public MoralPerson update(MoralPersonDTO moralPersonDTO) {

        MoralPerson mp = new MoralPerson();
        mp.setId(moralPersonDTO.getId());
        return getMoralPerson(moralPersonDTO, mp);
    }

    @Override
    public void delete(long id) {moralPersonRepo.deleteById(id);}

    @Override
    public List<MoralPerson> liste() {return moralPersonRepo.findAll();}
}
