package com.jas.erp.inventory.Services.implement;

import com.jas.erp.inventory.DTO.StocksEntryDTO;
import com.jas.erp.inventory.Services.StocksEntryService;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.inventory.repositories.StockEntryRepo;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Repository.MagasinRepository;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import javax.persistence.EntityNotFoundException;

@Service
@AllArgsConstructor
public class StocksEntryImpl implements StocksEntryService {


    private final StockEntryRepo stockEntryRepo;
    private final ProductRepo productRepo;
    private final MagasinRepository magRepo;


    @Override
    public StocksEntry addStock(StocksEntryDTO stocksEntryDTO,  int magId, long prodId) {

        StocksEntry ste = new StocksEntry();
        Magasin mag = magRepo.findById(magId).orElseThrow(EntityNotFoundException::new);
        ste.setMagasin(mag);
        Product prod = productRepo.findById(prodId).orElseThrow(EntityNotFoundException::new);
        ste.setProducts(prod);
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


        return stockEntryRepo.save(ste);
    }
}
