package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.Service.LocationService;
import com.jas.erp.tierce.model.Location;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/kyria")
public class LocationController {

    private final LocationService locService;

   @DeleteMapping("location/del/{id}")
    public void deleteById(@PathVariable long id) {locService.delete(id);}

   @GetMapping("location/{id}")
    public Optional<Location> locationById(@PathVariable long id) {return locService.locationById(id);}

    @GetMapping("location/list")
    public List<Location> list() {return locService.list();}

    @PostMapping("location/add/{personId}")
    public ResponseEntity<Location> add(@RequestBody LocationDTO locationDTO, @PathVariable long personId){
        return new ResponseEntity<>(locService.create(locationDTO, personId), HttpStatus.CREATED);
    }

     @PutMapping("location/up/{id}/{personId}")
    public ResponseEntity<Location> update(@RequestBody LocationDTO locationDTO, @PathVariable long id, @PathVariable long personId){
        return new ResponseEntity<>(locService.update(locationDTO, id, personId), HttpStatus.CREATED);
    }

    @PatchMapping("location/updateStatus/locId/{id}")
    public ResponseEntity<Location> updateStatus(@RequestBody LocationDTO locationDTO, @PathVariable long id){
       return new ResponseEntity<>(locService.updateStatus(locationDTO,id),HttpStatus.OK);
    }




}
