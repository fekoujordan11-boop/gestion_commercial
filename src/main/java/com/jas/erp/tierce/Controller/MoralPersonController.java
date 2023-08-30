package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/kyria")
@AllArgsConstructor
public class MoralPersonController {

    private final MoralPersonService moralPersonService;

    @DeleteMapping("moral/{id}")
    public void delete(@PathVariable long id){moralPersonService.delete(id);}
    @GetMapping("moral/list")
    public List<MoralPerson> liste(){return moralPersonService.liste();}

    @PostMapping("moral/create")
    public ResponseEntity<MoralPerson> create(@RequestBody MoralPersonDTO moralPersonDTO){
        return new ResponseEntity<>(moralPersonService.create(moralPersonDTO), HttpStatus.CREATED);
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
