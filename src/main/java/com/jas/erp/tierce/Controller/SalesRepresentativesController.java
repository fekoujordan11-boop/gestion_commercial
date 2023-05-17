package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.Service.SalesRepresentativesService;
import com.jas.erp.tierce.model.SalesRepresentatives;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/sales")
@AllArgsConstructor
public class SalesRepresentativesController {
    private  final SalesRepresentativesService salesservice;

    @DeleteMapping("{id}")
    public void delete(long id) {salesservice.delete(id);}
    @GetMapping
    public List<SalesRepresentatives> liste() {return salesservice.liste();}

}
