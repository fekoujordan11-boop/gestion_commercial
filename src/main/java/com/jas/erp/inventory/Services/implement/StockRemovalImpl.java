package com.jas.erp.inventory.Services.implement;

import com.jas.erp.exceptions.ApiExceptionHandler;
import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.inventory.DTO.StockRemovalDTO;
import com.jas.erp.inventory.Services.StockRemovalService;
import com.jas.erp.inventory.models.Stock;
import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.inventory.repositories.StockRemovalRepo;
import com.jas.erp.inventory.repositories.StockRepository;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import javax.persistence.EntityNotFoundException;

@Service
@AllArgsConstructor
public class StockRemovalImpl implements StockRemovalService {
    private final  StockRemovalRepo stockRemovalRepo;
    private final  StockRepository stockRepo;
    private final ProductRepo productRepo;

    @Override
    public StockRemoval addSort(StockRemovalDTO stockRemovalDTO, long steId, long prodId) {
        Stock stock = stockRepo.findById(steId).orElseThrow(EntityNotFoundException::new);
        Product prod = productRepo.findById(prodId).orElseThrow(EntityNotFoundException::new);
        StockRemoval str = new StockRemoval();
        str.setOutputDate(stockRemovalDTO.getOutputDate());
        str.setBS_ask_quantity(stockRemovalDTO.getBS_ask_quantity());
        str.setBS_unit_outPut(prod.getUnitPrice());
        str.setBS_Price_output(str.getBS_ask_quantity() * str.getBS_unit_outPut());
        str.setMovementType(stockRemovalDTO.getMovementType());
        double ste = prod.getCurrentQuantity() - stockRemovalDTO.getBS_ask_quantity();
        prod.setCurrentQuantity(ste);
        str.setStock(stock);
        str.setProducts(prod);
        stockRemovalRepo.save(str);
        return str;
    }
}
