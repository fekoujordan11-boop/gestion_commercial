package com.jas.erp.inventory.Services.implement;

import com.jas.erp.exceptions.ApiExceptionHandler;
import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.inventory.DTO.StockRemovalDTO;
import com.jas.erp.inventory.Enums.StockMovementType;
import com.jas.erp.inventory.Services.StockRemovalService;
import com.jas.erp.inventory.models.Stock;
import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.inventory.repositories.StockEntryRepo;
import com.jas.erp.inventory.repositories.StockRemovalRepo;
import com.jas.erp.inventory.repositories.StockRepository;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Repository.MagasinRepository;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import javax.persistence.EntityNotFoundException;

@Service
@AllArgsConstructor
public class StockRemovalImpl implements StockRemovalService {

    private final  StockRemovalRepo stockRemovalRepo;
    private final ProductRepo productRepo;
    private final MagasinRepository magRepo;
    private final StockEntryRepo stockEntryRepo;

    @Override
    public StockRemoval addSort(StockRemovalDTO stockRemovalDTO, int magId, long prodId) {

        StockRemoval str = new StockRemoval();
        Magasin mag = magRepo.findById(magId).orElseThrow(EntityNotFoundException::new);
        str.setMagasin(mag);
        Product prod = productRepo.findById(prodId).orElseThrow(EntityNotFoundException::new);
        str.setProducts(prod);
        str.setOutputDate(stockRemovalDTO.getOutputDate());
        str.setBS_ask_quantity(stockRemovalDTO.getBS_ask_quantity());
        str.setBS_unit_outPut(prod.getUnitPrice());
        str.setBS_Price_output(str.getBS_ask_quantity() * str.getBS_unit_outPut());
        str.setMovementType(stockRemovalDTO.getMovementType());
        double ste = prod.getCurrentQuantity() - stockRemovalDTO.getBS_ask_quantity();
        prod.setCurrentQuantity(ste);
        stockRemovalRepo.save(str);
        return str;
    }

    @Override
    public void transfer(StockRemovalDTO stockRemovalDTO, int magOut, int magIn, long prodId) {
        Magasin mag1 = magRepo.findById(magOut).orElseThrow(EntityNotFoundException::new);
        Magasin mag2 = magRepo.findById(magIn).orElseThrow(EntityNotFoundException::new);
        Product prod = productRepo.findById(prodId).orElseThrow(EntityNotFoundException::new);
        StockRemoval str = new StockRemoval();
        str.setMovementType(StockMovementType.TRANSFER_DEPOT);
        str.setMagasin(mag1);
        str.setProducts(prod);
        str.setBS_ask_quantity(stockRemovalDTO.getBS_ask_quantity());
        double steIn = prod.getCurrentQuantity() - stockRemovalDTO.getBS_ask_quantity();
        prod.setCurrentQuantity(steIn);
        stockRemovalRepo.save(str);
        StocksEntry st = new StocksEntry();
        st.setSN_EntryQuantity(stockRemovalDTO.getBS_ask_quantity());
        st.setProducts(prod);
        st.setMagasin(mag2);
        stockEntryRepo.save(st);
    }
}
