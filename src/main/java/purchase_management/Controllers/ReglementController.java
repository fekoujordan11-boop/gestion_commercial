package purchase_management.Controllers;


import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import purchase_management.DTO.ReglementDTO;
import purchase_management.Models.Reglement;
import purchase_management.Repository.ReglementRepository;
import purchase_management.Service.ReglementService;

import java.io.IOException;
import java.util.List;
import java.util.Optional;


@AllArgsConstructor
@RestController
@RequestMapping("/payment")
public class ReglementController {

    private final ReglementService reglementService;
    private final ReglementRepository reglementRepository;


    @GetMapping
    public List<Reglement> findAll(){return reglementService.findAll();}

    @GetMapping("/list/{id}")
    public Optional<Reglement> getpayment(@PathVariable int id){return reglementService.getpayment(id);}

    @PostMapping("/create")
    public ResponseEntity<Reglement> create(@RequestBody ReglementDTO reglementDTO){
        return  new ResponseEntity<>(reglementService.create(reglementDTO), HttpStatus.CREATED);
    }

    @GetMapping("/print")
    public String printpdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        return reglementService.printpdf(response,reglementRepository.findAll());
    }
    @PostMapping("/confirm/{id}")
   public Optional<Reglement> confirm(@PathVariable int id){
        return reglementService.confirmpayment(id);
   }

}
