package gestion_produit.Controllers;

import gestion_produit.DTOS.UnitDTO;
import gestion_produit.Models.Unit;
import gestion_produit.Services.UnitService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/unit")
@RestController
@AllArgsConstructor
public class UnitController {

    private final UnitService unitService;

    @PostMapping("/create")
    public ResponseEntity<Unit> createunit(@RequestBody UnitDTO unitDTO){
        return new ResponseEntity<>(unitService.createunit(unitDTO), HttpStatus.OK);
    }
}
