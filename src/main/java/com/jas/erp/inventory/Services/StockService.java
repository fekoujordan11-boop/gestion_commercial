package com.jas.erp.inventory.Services;

import com.jas.erp.inventory.DTO.StockDTO;
import com.jas.erp.inventory.models.Stock;

public interface StockService {

    Stock addStock(StockDTO stockDTO,Long pro_id);
}
