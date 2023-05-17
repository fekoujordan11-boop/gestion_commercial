package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.Service.MoralPersonService;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/moper")
@AllArgsConstructor
public class MoralPersonController {

    private final MoralPersonService moralPersonService;

    @DeleteMapping("{id}")
    public void delete(@PathVariable long id){moralPersonService.delete(id);}
    @GetMapping
    public List<MoralPerson> liste(){return moralPersonService.liste();}
}
