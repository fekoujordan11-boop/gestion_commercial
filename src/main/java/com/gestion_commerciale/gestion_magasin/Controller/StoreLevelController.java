package  com.gestion_commerciale.gestion_magasin.Controller;


import com.gestion_commerciale.gestion_commande.Exception.ResourceNotFoundException;
import com.gestion_commerciale.gestion_magasin.DTO.StoreLevelDTO;
import com.gestion_commerciale.gestion_magasin.Entity.StoreLevel;
import com.gestion_commerciale.gestion_magasin.Repository.StoreLevelRepository;
import com.gestion_commerciale.gestion_magasin.Service.StoreLevelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/store/level")
public class StoreLevelController {
    private final StoreLevelRepository storeLevelRepository;
    private final StoreLevelService storeLevelService;

    public StoreLevelController(StoreLevelRepository storeLevelRepository, StoreLevelService storeLevelService) {
        this.storeLevelRepository = storeLevelRepository;
        this.storeLevelService = storeLevelService;
    }

    @GetMapping
    public List<StoreLevel> getAllLevel(){return storeLevelRepository.findAll();}

    @GetMapping("{id}")
    public ResponseEntity<StoreLevel> getLevelById(@PathVariable int id){
        StoreLevel level = storeLevelRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("la magasin n'existe pas pour l'id:" +id));
        return ResponseEntity.ok(level);
    }

    @PostMapping("/create")
    public ResponseEntity<StoreLevel> createstorelvl(@RequestBody StoreLevelDTO storeLevelDTO){
        return new ResponseEntity<>(storeLevelService.createstorelvl(storeLevelDTO), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<StoreLevel> updatestorelvl(@RequestBody StoreLevelDTO storeLevelDTO){
        return new ResponseEntity<>(storeLevelService.updatestorelvl(storeLevelDTO), HttpStatus.CREATED);
    }

    @DeleteMapping("{id}")
    public void deletestorelvl(@PathVariable("id") int id){storeLevelService.deletestorelvl(id);}

//    @GetMapping("/report")
//    public String generateReport(HttpServletResponse response) throws IOException, JRException {return storeLevelService.generatereport(response);}

    @GetMapping("/print")
    public String printpdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return storeLevelService.printpdf(response);
    }
}
