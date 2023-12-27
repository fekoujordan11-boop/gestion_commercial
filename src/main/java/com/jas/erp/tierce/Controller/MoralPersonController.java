package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Service.Implements.MoralPersonImpl;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.text.ParseException;
import java.util.List;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class MoralPersonController {

    private final MoralPersonService moralPersonService;
    private final MoralPersonImpl moralPersonImpl;

    @PostConstruct
    public void initCompany(){moralPersonImpl.initPerson();}
    @DeleteMapping("moral/{id}")
    public void delete(@PathVariable long id){moralPersonService.delete(id);}
    @GetMapping("moral/list")
    public List<MoralPerson> liste(){return moralPersonService.liste();}

    @PostMapping(value = {"moral/create"},consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ResponseEntity<MoralPerson> create(@RequestPart MoralPersonDTO moralPersonDTO, @RequestPart MultipartFile logo) throws IOException {
        return new ResponseEntity<>(moralPersonService.create(moralPersonDTO,logo), HttpStatus.CREATED);
    }

    @PutMapping("moral/update")
     public ResponseEntity<MoralPerson> update(@RequestBody MoralPersonDTO moralPersonDTO){
        return new ResponseEntity<>(moralPersonService.update(moralPersonDTO), HttpStatus.CREATED);
    }

    @PatchMapping("moral/updateStatus/moralId/{id}")
    public ResponseEntity<MoralPerson> updateStatus(@RequestBody MoralPersonDTO moralPersonDTO, @PathVariable long id){
        return new ResponseEntity<>(moralPersonService.updateStatus(moralPersonDTO,id),HttpStatus.OK);
    }


}
