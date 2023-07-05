package com.jas.erp.inventory.Services;

import com.jas.erp.inventory.DTO.StockInventoryDTO;
import com.jas.erp.inventory.models.StockInventory;

public interface StockInventoryService {

    StockInventory addInventory(StockInventoryDTO stockInventoryDTO, long prodId);


}
