package com.jas.erp.tierce.Controller;

import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.Service.LocationService;
import com.jas.erp.tierce.model.Location;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/loca")
public class LocationController {

    private final LocationService locService;

    @PostMapping("/add/{piers_id}")
    public ResponseEntity<Location> add(@RequestBody LocationDTO locationDTO, @PathVariable long piers_id){
        return new ResponseEntity<>(locService.create(locationDTO,piers_id), HttpStatus.CREATED);
    }

     @PutMapping("/up/{id}/{piers_id}")
    public ResponseEntity<Location> update(@RequestBody LocationDTO locationDTO, @PathVariable long id, @PathVariable long piers_id){
        return new ResponseEntity<>(locService.update(locationDTO, id,piers_id), HttpStatus.CREATED);
    }




}
