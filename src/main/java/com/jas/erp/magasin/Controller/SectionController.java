package com.jas.erp.magasin.Controller;


import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.magasin.DTO.SectionDTO;
import com.jas.erp.magasin.Entity.Section;
import com.jas.erp.magasin.Repository.SectionRepository;
import com.jas.erp.magasin.Service.SectionService;
import com.jas.erp.magasin.Specification.SectionSpec;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/kyria")
public class SectionController {

    private final SectionRepository sectionRepository;
    private final SectionService sectionService;

    public SectionController(SectionRepository sectionRepository, SectionService sectionService) {
        this.sectionRepository = sectionRepository;
        this.sectionService = sectionService;
    }

    @GetMapping("section/list")
    public List<Section> getAllSection(){return sectionRepository.findAll();}

    @GetMapping("section/{id}")
    public ResponseEntity<Section> getSectionById(@PathVariable int id){
        Section sec = sectionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("la section n'existe pas pour l'id:" +id));
        return ResponseEntity.ok(sec);
    }

    @PostMapping("section/create/magasin/{magId}/person/{perId}")
    public ResponseEntity<Section> createSection(@RequestBody SectionDTO sectionDTO, @PathVariable int magId, @PathVariable long perId){
        return new ResponseEntity<>(sectionService.createSection(sectionDTO,magId,perId), HttpStatus.CREATED);
    }

    @PutMapping("section/update/sec/{id}/magasin/{magId}/person/{perId}")
    public ResponseEntity<Section> updateSection(@RequestBody SectionDTO sectionDTO, @PathVariable int id, @PathVariable int magId, @PathVariable long perId){
        return new ResponseEntity<>(sectionService.updateSection(sectionDTO,id,magId,perId), HttpStatus.CREATED);
    }

    @DeleteMapping("section/{id}")
    public void deleteSection(@PathVariable("id") int id){sectionService.deleteSection(id);}

    @GetMapping("section/search")
    public List<Section> searchSection(@RequestParam(value = "description", required = false) String sec_description,
                                       @RequestParam(value = "manager", required = false) String sec_manager) {
        Specification<Section> specification = Specification.where(SectionSpec.hasDescription(sec_description).or(SectionSpec.hasManager(sec_manager)));
        return sectionRepository.findAll(specification);
    }


    @GetMapping("section/print")
    public String printPdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return sectionService.printPdf(response);
    }
}
