package com.jas.erp.inventory.Services;

import com.jas.erp.inventory.DTO.StockRemovalDTO;
import com.jas.erp.inventory.models.StockRemoval;

public interface StockRemovalService {

    StockRemoval addSort(StockRemovalDTO stockRemovalDTO, int magId,long prodId);
    void transfer(StockRemovalDTO stockRemovalDTO, int magOut, int magIn, long prodId);




}
