package  com.gestion_commerciale.gestion_magasin.Controller;

import com.gestion_commerciale.gestion_commande.Exception.ResourceNotFoundException;
import com.gestion_commerciale.gestion_magasin.DTO.MagasinDTO;
import com.gestion_commerciale.gestion_magasin.Entity.Magasin;
import com.gestion_commerciale.gestion_magasin.Repository.MagasinRepository;
import com.gestion_commerciale.gestion_magasin.Service.MagasinService;
import com.gestion_commerciale.gestion_magasin.Specification.MagasinSpec;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/store/magasin")
public class
MagasinController {

    private final MagasinRepository magasinRepository;
    private final MagasinService magasinService;

    public MagasinController(MagasinRepository magasinRepository, MagasinService magasinService) {
        this.magasinRepository = magasinRepository;
        this.magasinService = magasinService;
    }

    @GetMapping
    public List<Magasin> getAllMagasin(){return magasinRepository.findAll();}

    @GetMapping("{id}")
    public ResponseEntity<Magasin> getMagasinById(@PathVariable int id){
        Magasin mag = magasinRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("la magasin n'existe pas pour l'id:" +id));
    return ResponseEntity.ok(mag);
    }

    @PostMapping(value = {"/create"})
    public ResponseEntity<Magasin> createmagasin(@RequestBody MagasinDTO magasinDTO){
        return new ResponseEntity<>(magasinService.createmagasin(magasinDTO), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<Magasin> updatemagasin(@RequestBody MagasinDTO magasinDTO){
        return new ResponseEntity<>(magasinService.updatemagasin(magasinDTO), HttpStatus.CREATED);
    }

    @DeleteMapping("{id}")
    public void deletemagasin(@PathVariable("id") int id){magasinService.deletemagasin(id);}

    @GetMapping("/search")
    public List<Magasin> searchMagasin(@RequestParam(value = "location", required = false) String str_location,
                                       @RequestParam(value = "manager", required = false) String str_manager) {
        Specification<Magasin> specification = Specification.where(MagasinSpec.haslocation(str_location).or(MagasinSpec.hasManager(str_manager)));
        return magasinRepository.findAll(specification);
    }

//    @GetMapping("/report")
//    public String generateReport(HttpServletResponse response) throws IOException, JRException
//    {
//        return magasinService.generatereport(response);
//    }

    @GetMapping("/print")
    public String printpdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return magasinService.printpdf(response,magasinRepository.findAll());
    }


}
