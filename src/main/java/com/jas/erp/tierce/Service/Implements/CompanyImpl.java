package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.tierce.DTO.CompanyDTO;
import com.jas.erp.tierce.DTO.CompanyResponse;
import com.jas.erp.tierce.Enums.Devise;
import com.jas.erp.tierce.Repository.CompanyRepo;
import com.jas.erp.tierce.Service.CompanyService;
import com.jas.erp.tierce.Utils.ListCompanyPerson;
import com.jas.erp.tierce.model.Company;
import com.jas.erp.tierce.model.Person;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

import static com.jas.erp.tierce.Enums.Regime.*;

@Service
@RequiredArgsConstructor
public class CompanyImpl implements CompanyService {

    private final CompanyRepo companyRepo;
    private final StorageLogoService storageSer;


    @Override
    public CompanyResponse addCompany(CompanyDTO companyDTO, MultipartFile logo) throws IOException {
        Company company;
        if (companyRepo.count() > 0) {
            throw new ApiRequestException("il ne doit exister qu'une seule company");
        } else {
            company = new Company();
            company.setRaisonSocial(companyDTO.getRaisonSocial());
            company.setNUI(companyDTO.getNUI());
            company.setTaxPayerNumber(companyDTO.getTaxPayerNumber());
            company.setTradeRegister(companyDTO.getTradeRegister());
            company.setWebsite(companyDTO.getWebsite());
            company.setDescription(companyDTO.getDescription());
            company.setDevise(Devise.FCFA);
            company.setCompanyType(companyDTO.getCompanyType());
            company.setCompanyCategory(companyDTO.getCompanyCategory());
            company.setRegime(companyDTO.getRegime());
            if (companyDTO.getRegime() == SIMPLIFIE || companyDTO.getRegime() == IMPOT_LIBERATOIRE) {
                company.setTva(0);
            } else if (companyDTO.getRegime() == REEL) {
                company.setTva(companyDTO.getTva());
            }
            company.setLogo(storageSer.uploadImageToFileSystem(logo));
            companyRepo.save(company);
        }
        CompanyResponse cp = new CompanyResponse();
        cp.setRaisonSocial(companyDTO.getRaisonSocial());
        cp.setNUI(companyDTO.getNUI());
        cp.setTradeRegister(companyDTO.getTradeRegister());
        cp.setDescription(companyDTO.getDescription());
        cp.setCompanyType(companyDTO.getCompanyType());
        cp.setCompanyCategory(companyDTO.getCompanyCategory());
        cp.setRegime(companyDTO.getRegime());
        cp.setLogo(company.getLogo());
        return cp;
    }

    @Override
    public List<Person> personByCompany() {return companyRepo.listPersonCompany();}
}
