package com.jas.erp.inventory.Services;

import com.jas.erp.inventory.DTO.StockInventoryDTO;
import com.jas.erp.inventory.models.StockInventory;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;

public interface StockInventoryService {

    StockInventory addInventory(StockInventoryDTO stockInventoryDTO, long prodId);
    String printPdf(HttpServletResponse response, long prodID, Date startDate, Date endDate)throws IOException;
}
