package com.jas.erp.inventory.Services.implement;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.inventory.DTO.StockDTO;
import com.jas.erp.inventory.Services.StockService;
import com.jas.erp.inventory.models.Stock;
import com.jas.erp.inventory.repositories.StockRepository;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Repository.MagasinRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;
    private final MagasinRepository magasinRepository;

    @Override
    public Stock addStock(StockDTO stockDTO,int mag_id) {
        Magasin magasin = magasinRepository.findById(mag_id).orElseThrow(()-> new ApiRequestException("ce magasin n'existe pas"));
        Stock stock= new Stock();
        stock.setMagasin(magasin);
//        stock.setMaximumThreshold(stockDTO.getMaximumThreshold());
//        stock.setMinimumThreshold(stockDTO.getMinimumThreshold());
//        stock.setPerishable(false);
//        stock.setPerishableDate(stockDTO.getPerishableDate());
//        stock.setType(stockDTO.getType());
        return stockRepository.save(stock);
    }
}
