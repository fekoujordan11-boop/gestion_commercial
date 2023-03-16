package  com.gestion_commerciale.gestion_magasin.Controller;


import com.gestion_commerciale.gestion_commande.Exception.ResourceNotFoundException;
import com.gestion_commerciale.gestion_magasin.DTO.StoreColumnDTO;
import com.gestion_commerciale.gestion_magasin.Entity.StoreColumn;
import com.gestion_commerciale.gestion_magasin.Repository.StoreColumnRepository;
import com.gestion_commerciale.gestion_magasin.Service.StoreColumnService;
import com.gestion_commerciale.gestion_magasin.Specification.StoreColumnSpec;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/store/stcol")
public class StoreColumnController {
    private final StoreColumnRepository storeColumnRepository;
    private final StoreColumnService storeColumnService;

    public StoreColumnController(StoreColumnRepository storeColumnRepository, StoreColumnService storeColumnService) {
        this.storeColumnRepository = storeColumnRepository;
        this.storeColumnService = storeColumnService;
    }

    @GetMapping
    public List<StoreColumn> getAllStorecol(){return storeColumnRepository.findAll();}

    @GetMapping("{id}")
    public ResponseEntity<StoreColumn> getStorecolById(@PathVariable int id){
        StoreColumn stcol = storeColumnRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("la section n'existe pas pour l'id:" +id));
        return ResponseEntity.ok(stcol);
    }

    @PostMapping("/create")
    public ResponseEntity<StoreColumn> createstcol(@RequestBody StoreColumnDTO storeColumnDTO){
        return new ResponseEntity<>(storeColumnService.createstcol(storeColumnDTO), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<StoreColumn> updatestcol(@RequestBody StoreColumnDTO storeColumnDTO){
        return new ResponseEntity<>(storeColumnService.updatestcol(storeColumnDTO), HttpStatus.CREATED);
    }

    @DeleteMapping("{id}")
    public void deletestcol(@PathVariable("id") int id){storeColumnService.deletestcol(id);}

    @GetMapping("/search")
    public List<StoreColumn> searchSection(@RequestParam(value = "description", required = false) String col_description) {
        Specification<StoreColumn> specification = Specification.where(StoreColumnSpec.hasDescription(col_description));
        return storeColumnRepository.findAll(specification);
    }
}
