package com.jas.erp.tierce.Service;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.model.MoralPerson;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.Optional;

public interface MoralPersonService {
    MoralPerson create(MoralPersonDTO moralPersonDTO, MultipartFile logo) throws IOException;
    MoralPerson update(MoralPersonDTO moralPersonDTO);
    void initPerson();
    void delete(long id);
    List<MoralPerson> liste();
    MoralPerson updateStatus(MoralPersonDTO moralPersonDTO, long id);
}
