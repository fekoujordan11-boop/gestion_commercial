package com.jas.erp.inventory.Services.implement;

import com.jas.erp.inventory.DTO.StocksEntryDTO;
import com.jas.erp.inventory.Services.StocksEntryService;
import com.jas.erp.inventory.models.Stock;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.inventory.repositories.StockEntryRepo;
import com.jas.erp.inventory.repositories.StockRepository;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import javax.persistence.EntityNotFoundException;
import java.util.List;

@Service
@AllArgsConstructor
public class StocksEntryImpl implements StocksEntryService {


    private final StockEntryRepo stockEntryRepo;
    private final ProductRepo productRepo;
    private final StockRepository stockRepository;


    @Override
    public StocksEntry addStock(StocksEntryDTO stocksEntryDTO, long prodId , long stkId) {
        Product prod = productRepo.findById(prodId).orElseThrow(EntityNotFoundException::new);
        Stock stock  = stockRepository.findById(stkId).orElseThrow(EntityNotFoundException::new);
        StocksEntry ste = new StocksEntry();
        ste.setType(stocksEntryDTO.getType());
        ste.setSEN_EntryDate(stocksEntryDTO.getSEN_EntryDate());
        ste.setSN_EntryQuantity(stocksEntryDTO.getSN_EntryQuantity());
        ste.setSN_EntryUnitPrice(prod.getUnitPrice());
        ste.setStock_maximum(stocksEntryDTO.getStock_maximum());
        ste.setStock_minimum(stocksEntryDTO.getStock_minimum());
        prod.setStock_maximum(ste.getStock_maximum());
        prod.setStock_minimum(ste.getStock_minimum());
        prod.setCurrentQuantity(prod.getCurrentQuantity() + ste.getSN_EntryQuantity());
        ste.setSEN_Unit(prod.getUnit().getName());
        ste.setReference(prod.getReference());
        ste.setSEN_TotalAmount(ste.getSN_EntryQuantity() * ste.getSN_EntryUnitPrice());
        ste.setProducts(prod);
        ste.setStock(stock);
        return stockEntryRepo.save(ste);
    }
}
