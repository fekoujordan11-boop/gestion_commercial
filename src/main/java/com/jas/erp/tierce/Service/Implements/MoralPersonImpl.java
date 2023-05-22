package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Enums.CompanyType;
import com.jas.erp.tierce.Enums.Devise;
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

        MoralPerson mp = new MoralPerson();
        mp.setAcronym(moralPersonDTO.getAcronym());
        mp.setLogo(moralPersonDTO.getLogo());
        mp.setNUI(moralPersonDTO.getNUI());
        mp.setTaxpayernumber(moralPersonDTO.getTaxpayernumber());
        mp.setTraderegister(moralPersonDTO.getTraderegister());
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
        mp.setAcronym(moralPersonDTO.getAcronym());
        mp.setLogo(moralPersonDTO.getLogo());
        mp.setNUI(moralPersonDTO.getNUI());
        mp.setTaxpayernumber(moralPersonDTO.getTaxpayernumber());
        mp.setTraderegister(moralPersonDTO.getTraderegister());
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
    public void delete(long id) {moralPersonRepo.deleteById(id);}

    @Override
    public List<MoralPerson> liste() {return moralPersonRepo.findAll();}
}
