package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Response.MoralPersonResponse;
import com.jas.erp.tierce.Response.MoralPersonResponseUpdate;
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

    @DeleteMapping("moral/{id}")
    public void delete(@PathVariable long id){moralPersonService.delete(id);}

    @GetMapping("moral/list")
    public List<MoralPersonResponse> getAll(){return moralPersonService.liste();}

    @PostMapping("moral/create")
    public ResponseEntity<MoralPerson> create(@RequestBody MoralPersonDTO moralPersonDTO) {
        return new ResponseEntity<>(moralPersonService.create(moralPersonDTO), HttpStatus.CREATED);
    }

    @PutMapping("moral/update/{id}")
     public ResponseEntity<MoralPerson> update(@RequestBody MoralPersonDTO moralPersonDTO, @PathVariable long id){
        return new ResponseEntity<>(moralPersonService.update(moralPersonDTO,id), HttpStatus.CREATED);
    }




}
