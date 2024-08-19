package com.jas.erp.inventory.Services;

import com.jas.erp.inventory.DTO.StocksEntryDTO;
import com.jas.erp.inventory.Response.StockEntryResponse;
import com.jas.erp.inventory.Response.StockEntryUpdateResponse;

import java.util.List;

public interface StocksEntryService {

    StockEntryResponse addStock(StocksEntryDTO stocksEntryDTO, int magId, long proId);

    StockEntryResponse getById(long id);

    List<StockEntryResponse> getProdByStock(long id);

    List<StockEntryResponse> AllStockEntry();

    StockEntryUpdateResponse updateStock(StocksEntryDTO stocksEntryDTO, long steId, int magId, long proId);

    void deleteStock(long steId, long prodId);


}
