package com.jas.erp.inventory.controllers;

import com.jas.erp.inventory.DTO.StockRemovalDTO;
import com.jas.erp.inventory.Response.StockRemovalResponse;
import com.jas.erp.inventory.Response.StockRemovalUpdateResponse;
import com.jas.erp.inventory.Services.StockRemovalService;
import com.jas.erp.inventory.models.StockRemoval;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.Path;
import java.util.List;

@RequestMapping("/kyria")
@RestController
@AllArgsConstructor
public class StockRemovalControllers {

    private final StockRemovalService strService;

    @PostMapping("remove/add/mag/{magId}/prod/{prodId}")
    public ResponseEntity<StockRemovalResponse> addSort(@RequestBody StockRemovalDTO stockRemovalDTO,@PathVariable int magId, @PathVariable long prodId){
        return new ResponseEntity<>(strService.addSort(stockRemovalDTO,magId,prodId), HttpStatus.CREATED);
    }

    @PutMapping("remove/update/{strId}/mag/{magId}/prod/{prodId}")
    public ResponseEntity<StockRemovalUpdateResponse> updateSorti(@RequestBody StockRemovalDTO stockRemovalDTO, @PathVariable long strId , @PathVariable int magId, @PathVariable long prodId){
        return new ResponseEntity<>(strService.updateSorti(stockRemovalDTO,strId,magId,prodId), HttpStatus.CREATED);
    }

    @GetMapping("remove/{id}")
    public StockRemovalResponse sortiById(@PathVariable long id){return strService.getById(id);}

    @GetMapping("remove/all")
    public List<StockRemovalResponse> sortiAll(){return strService.getAll();}

    @DeleteMapping("remove/stock/{strId}/product/{prodId}")
    public void delete(@PathVariable long strId, @PathVariable long prodId){strService.delete(strId,prodId);}

    @GetMapping("remove/allByProduct/{id}")
    public List<StockRemovalResponse> getAllByProduct(@PathVariable long id){return strService.getAllByProduct(id);}

    @PostMapping("remove/transfer/magOut/{magOut}/magin/{magIn}/prod/{prodId}")
    public void transfer(@RequestBody StockRemovalDTO stockRemovalDTO, @PathVariable int magOut, @PathVariable int magIn, @PathVariable long prodId){
        strService.transfer(stockRemovalDTO,magOut,magIn,prodId);
    }
}
