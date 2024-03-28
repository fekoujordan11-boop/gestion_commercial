package com.jas.erp.base.service.impl;

import com.github.javafaker.Faker;
import com.jas.erp.base.dto.BaseCompanyDto;
import com.jas.erp.base.dto.BaseCompleteDto;
import com.jas.erp.base.mapper.BaseCompanyMapper;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.base.repository.BaseCompanyRepo;
import com.jas.erp.base.response.BaseCompanyResponse;
import com.jas.erp.base.response.BaseCompleteResponse;
import com.jas.erp.base.service.BaseCompanyService;
import com.jas.erp.license.models.License;
import com.jas.erp.license.services.LicenseService;
import com.jas.erp.tierce.Repository.MoralPersonRepo;
import com.jas.erp.tierce.Service.Implements.StorageLogoService;
import com.jas.erp.tierce.model.MoralPerson;
import com.jas.erp.user.DTO.UserDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.SecureRandom;
import java.util.*;

@Service
@RequiredArgsConstructor

public class BaseCompanyServiceImpl implements BaseCompanyService {

    private final BaseCompanyRepo baseCompanyRepo;

    private  final LicenseService licenseService;

    private final BaseCompanyMapper baseCompanyMapper;

    private final MoralPersonRepo moralPersonRepo;

    private final StorageLogoService storageLogoService;

    private final Faker faker;



    @Override
    public BaseCompanyResponse createBase(BaseCompanyDto baseCompanyDto, MultipartFile file) throws IOException {
//       if(baseCompanyRepo.count()>0){
//           throw new ApiRequestException("only one parent company can exist");
//       }else {
           BaseCompany baseCompany = new BaseCompany();
           baseCompany.setTaxPayerNumber( baseCompanyDto.getTaxPayerNumber() );
           baseCompany.setRaisonSocial( baseCompanyDto.getRaisonSocial() );
           baseCompany.setNUI( baseCompanyDto.getNUI() );
           baseCompany.setTradeRegister( baseCompanyDto.getTradeRegister() );
           baseCompany.setTva( baseCompanyDto.getTva() );
           baseCompany.setWebsite( baseCompanyDto.getWebsite() );
           baseCompany.setDescription( baseCompanyDto.getDescription() );
           baseCompany.setDevise( baseCompanyDto.getDevise() );
           baseCompany.setCompanyCategory( baseCompanyDto.getCompanyCategory() );
           baseCompany.setCompanyType( baseCompanyDto.getCompanyType() );
           baseCompany.setRegime( baseCompanyDto.getRegime() );
           baseCompany.setStatus( baseCompanyDto.getStatus() );
           baseCompany.setFileRegister(storageLogoService.uploadImageToFileSystem(file));
           //enregistrer en BD
           baseCompanyRepo.save(baseCompany);
           BaseCompanyResponse baseCompanyResponse = baseCompanyMapper.mapToResponse(baseCompany);
           return baseCompanyResponse;
       //}
    }


    @Override
    public BaseCompleteResponse createNewCompany(BaseCompleteDto baseCompleteDto, MultipartFile file) throws IOException {

        //step 1
        BaseCompanyResponse baseCompanyResponse =     createBase(baseCompleteDto.getBaseCompanyDto(), file);

        MoralPerson moralPerson = createMoralPerson(baseCompanyResponse);

        // step 2 : pour creer l'utilisateur
        Object user = this.callAPIExterneEnPost();


        // step 3 : pour initialiser une licence
        License license = this.licenseService.create(baseCompanyResponse.getId(),baseCompleteDto.getTypeLicenseId());

        BaseCompleteResponse baseCompleteResponse = new BaseCompleteResponse();

        baseCompleteResponse.setBaseCompanyResponse(baseCompanyResponse);
        baseCompleteResponse.setUser(user);
        baseCompleteResponse.setLicense(license);

        return baseCompleteResponse;
    }



    UserDTO callAPIExterneEnPost(/*Object data*/)  {
        RestTemplate restTemplate = new RestTemplate();
        UserDTO userDTO = new UserDTO();

        userDTO.setPassword(/*this.generateRandomPassword(12)*/generatePassword());
        userDTO.setPasswordConfirm(userDTO.getPassword());
        userDTO.setUserFirstName(generateName());
        userDTO.setUserLastName(generateLastName());
        userDTO.setEmail(/*this.generateRandomPassword2(5)+"@gmail.com"*/generateEmail());
        String apiUrl = "http://localhost:8083/user/registerNewUser";
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("email",userDTO.getEmail());
        requestBody.put("userFirstName",userDTO.getUserFirstName());
        requestBody.put("userLastName", userDTO.getUserLastName());
        requestBody.put("creationDate", "");
        requestBody.put("password", userDTO.getPassword());
        requestBody.put("passwordConfirm",userDTO.getPassword());
        List<Integer> roleIds = Arrays.asList(2);
        requestBody.put("roleIds", roleIds);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

        // Vous pouvez ajuster le type de retour selon le cas d'utilisation de votre API externe
        String response = restTemplate.postForObject(apiUrl, requestEntity, String.class);

        // Traitez la réponse selon vos besoins
        System.out.println("Réponse de l'API externe : " + response);
        return userDTO;
    }

    /*public String generateRandomPassword(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+";

        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(length);

        // Générer le mot de passe aléatoire caractère par caractère
        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(chars.length());
            sb.append(chars.charAt(randomIndex));
        }

        return sb.toString();
    }
    public String generateRandomPassword2(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz012345678";

        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(length);

        // Générer le mot de passe aléatoire caractère par caractère
        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(chars.length());
            sb.append(chars.charAt(randomIndex));
        }

        return sb.toString();
    }*/

    public MoralPerson createMoralPerson(BaseCompanyResponse baseCompany) {
        MoralPerson moralPerson = new MoralPerson();
        // Remplissez les détails de MoralPerson en utilisant les informations de BaseCompany
        moralPerson.setTaxPayerNumber(baseCompany.getTaxPayerNumber());
        moralPerson.setRaisonSocial(baseCompany.getRaisonSocial());
        moralPerson.setNUI(baseCompany.getNUI());
        moralPerson.setTradeRegister(baseCompany.getTradeRegister());
        moralPerson.setTva(baseCompany.getTva());
        moralPerson.setWebsite(baseCompany.getWebsite());
        moralPerson.setDescription(baseCompany.getDescription());
        moralPerson.setDevise(baseCompany.getDevise());
        moralPerson.setCompanyCategory(baseCompany.getCompanyCategory());
        moralPerson.setCompanyType(baseCompany.getCompanyType());
        moralPerson.setRegime(baseCompany.getRegime());
        moralPerson.setStatus(baseCompany.getStatus());

        // Enregistrez MoralPerson dans la base de données
        moralPersonRepo.save(moralPerson);

        return moralPerson;
    }

    public String generateName(){return faker.name().firstName();}
    public String generateLastName(){return  faker.name().lastName();}

    public String generateEmail(){return faker.internet().emailAddress();}

    public String generatePassword(){return faker.internet().password();}
}
