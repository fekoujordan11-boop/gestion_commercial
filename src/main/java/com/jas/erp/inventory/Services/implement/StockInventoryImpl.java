package com.jas.erp.inventory.Services.implement;

import com.jas.erp.inventory.DTO.StockInventoryDTO;
import com.jas.erp.inventory.Services.StockInventoryService;
import com.jas.erp.inventory.models.StockInventory;
import com.jas.erp.inventory.repositories.StockInventoryRepository;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;

@Service
@AllArgsConstructor
public class StockInventoryImpl implements StockInventoryService {

    private final StockInventoryRepository stiRepo;
    private final ProductRepo prodRepo;

    @Override
    public StockInventory addInventory(StockInventoryDTO stockInventoryDTO, long prodId) {
        Product prod = prodRepo.findById(prodId).orElseThrow(EntityNotFoundException::new);
        StockInventory sti = new StockInventory();
        sti.setObservations(prod.getDescription());
        sti.setReference(prod.getReference());
        sti.setInputQuantity(prod.getStocksEntry().getSN_EntryQuantity());
        sti.setRemovalSlipId(prod.getStockRemoval().getBS_ask_quantity());
        return stiRepo.save(sti);
    }
}
