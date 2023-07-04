package com.jas.erp.inventory.Services.implement;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.inventory.DTO.StockDTO;
import com.jas.erp.inventory.Services.StockService;
import com.jas.erp.inventory.models.Stock;
import com.jas.erp.inventory.repositories.StockRepository;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional

public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;
    private final ProductRepo productRepo;

    @Override
    public Stock addStock(StockDTO stockDTO) {
        Stock stock= new Stock();
        stock.setType(stockDTO.getType());
        return stockRepository.save(stock);
    }
}
