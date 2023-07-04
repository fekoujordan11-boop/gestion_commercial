package com.jas.erp.inventory.Services.implement;

import com.jas.erp.inventory.DTO.StockDTO;
import com.jas.erp.inventory.Services.StockService;
import com.jas.erp.inventory.models.Stock;
import com.jas.erp.inventory.repositories.StockRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;


    @Override
    public Stock addStock(StockDTO stockDTO) {
        Stock stock= new Stock();
        stock.setType(stockDTO.getType());
        return stockRepository.save(stock);
    }
}
