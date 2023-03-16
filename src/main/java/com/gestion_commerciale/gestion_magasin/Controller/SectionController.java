package  com.gestion_commerciale.gestion_magasin.Controller;


import com.gestion_commerciale.gestion_commande.Exception.ResourceNotFoundException;
import com.gestion_commerciale.gestion_magasin.DTO.SectionDTO;
import com.gestion_commerciale.gestion_magasin.Entity.Section;
import com.gestion_commerciale.gestion_magasin.Repository.SectionRepository;
import com.gestion_commerciale.gestion_magasin.Service.SectionService;
import com.gestion_commerciale.gestion_magasin.Specification.SectionSpec;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/store/section")
public class SectionController {

    private final SectionRepository sectionRepository;
    private final SectionService sectionService;

    public SectionController(SectionRepository sectionRepository, SectionService sectionService) {
        this.sectionRepository = sectionRepository;
        this.sectionService = sectionService;
    }

    @GetMapping
    public List<Section> getAllSection(){return sectionRepository.findAll();}

    @GetMapping("{id}")
    public ResponseEntity<Section> getSectionById(@PathVariable int id){
        Section sec = sectionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("la section n'existe pas pour l'id:" +id));
        return ResponseEntity.ok(sec);
    }

    @PostMapping("/create")
    public ResponseEntity<Section> createsection(@RequestBody SectionDTO sectionDTO){
        return new ResponseEntity<>(sectionService.createsection(sectionDTO), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<Section> updatesection(@RequestBody SectionDTO sectionDTO){
        return new ResponseEntity<>(sectionService.updatesection(sectionDTO), HttpStatus.CREATED);
    }

    @DeleteMapping("{id}")
    public void deletesection(@PathVariable("id") int id){sectionService.deletesection(id);}

    @GetMapping("/search")
    public List<Section> searchSection(@RequestParam(value = "description", required = false) String sec_description,
                                       @RequestParam(value = "manager", required = false) String sec_manager) {
        Specification<Section> specification = Specification.where(SectionSpec.hasDescription(sec_description).or(SectionSpec.hasManager(sec_manager)));
        return sectionRepository.findAll(specification);
    }

//    @GetMapping("/report")
//    public String generateReport(HttpServletResponse response) throws IOException, JRException
//    {
//        return sectionService.generatereport(response);
//    }

    @GetMapping("/print")
    public String printpdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return sectionService.printpdf(response);
    }
}
