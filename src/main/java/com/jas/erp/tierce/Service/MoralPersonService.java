package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Response.MoralPersonResponse;
import com.jas.erp.tierce.Response.MoralPersonResponseUpdate;
import com.jas.erp.tierce.model.MoralPerson;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.Optional;

public interface MoralPersonService {
    MoralPerson create(MoralPersonDTO moralPersonDTO);
    MoralPerson update(MoralPersonDTO moralPersonDTO, long id); 
    void delete(long id);
    List<MoralPersonResponse> liste();

}
