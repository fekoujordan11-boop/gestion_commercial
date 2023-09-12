package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Enums.Devise;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.Repository.MoralPersonRepo;

import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.EntityNotFoundException;
import java.io.IOException;
import java.util.List;

import static com.jas.erp.tierce.Enums.Regime.*;



@Service
@AllArgsConstructor
public class
MoralPersonImpl implements MoralPersonService {

    private final MoralPersonRepo moralPersonRepo;
    private final StorageLogoService storageSer;


    @Override
    public MoralPerson create(MoralPersonDTO moralPersonDTO, MultipartFile logo ) throws IOException {
        MoralPerson mp = new MoralPerson();
        getRaisonSocial(moralPersonDTO, mp);
        mp.setStatus(Statuts.DISABLED);
        mp.setLogo(storageSer.uploadImageToFileSystem(logo));
        return moralPersonRepo.save(mp);
    }



    @Override
    public MoralPerson update(MoralPersonDTO moralPersonDTO){

        MoralPerson mp = moralPersonRepo.findById(moralPersonDTO.getId()).orElseThrow(EntityNotFoundException::new);
        getRaisonSocial(moralPersonDTO, mp);
        return moralPersonRepo.save(mp);

    }

    private void getRaisonSocial(MoralPersonDTO moralPersonDTO, MoralPerson mp) {
        mp.setRaisonSocial(moralPersonDTO.getRaisonSocial());
        mp.setNUI(moralPersonDTO.getNui());
        mp.setTaxPayerNumber(moralPersonDTO.getTaxPayerNumber());
        mp.setTradeRegister(moralPersonDTO.getTradeRegister());
        mp.setWebsite(moralPersonDTO.getWebsite());
        mp.setDescription(moralPersonDTO.getDescription());
        mp.setDevise(Devise.FCFA);
        mp.setCompanyType(moralPersonDTO.getCompanyType());
        mp.setCompanyCategory(moralPersonDTO.getCompanyCategory());
        mp.setRegime(moralPersonDTO.getRegime());
        if (moralPersonDTO.getRegime() == SIMPLIFIE || moralPersonDTO.getRegime() == IMPOT_LIBERATOIRE){
            mp.setTva(0);
        }else if (moralPersonDTO.getRegime() == REEL){
            mp.setTva(moralPersonDTO.getTva());
        }
    }

    @Override
    public void delete(long id) {moralPersonRepo.deleteById(id);}

    @Override
    public List<MoralPerson> liste() {return moralPersonRepo.findAll();}

    @Override
    public MoralPerson updateStatus(MoralPersonDTO moralPersonDTO, long id) {
        MoralPerson mp = moralPersonRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        mp.setStatus(moralPersonDTO.getStatus());
        return moralPersonRepo.save(mp);
    }
}
