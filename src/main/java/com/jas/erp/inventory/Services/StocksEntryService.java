package com.jas.erp.inventory.Services;

import com.jas.erp.inventory.DTO.StocksEntryDTO;
import com.jas.erp.inventory.models.StocksEntry;

public interface StocksEntryService {

    StocksEntry addStock(StocksEntryDTO stocksEntryDTO, long prodId,long stkId);
}
