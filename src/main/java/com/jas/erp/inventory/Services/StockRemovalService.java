package com.jas.erp.inventory.Services;

import com.jas.erp.inventory.DTO.StockRemovalDTO;
import com.jas.erp.inventory.Response.StockEntryResponse;
import com.jas.erp.inventory.Response.StockRemovalResponse;
import com.jas.erp.inventory.Response.StockRemovalUpdateResponse;
import com.jas.erp.inventory.models.StockRemoval;

import java.util.List;

public interface StockRemovalService {

    StockRemovalResponse addSort(StockRemovalDTO stockRemovalDTO, int magId, long prodId);
    StockRemovalUpdateResponse updateSorti(StockRemovalDTO stockRemovalDTO, long srtId, int magId, long prodId);
    StockRemovalResponse getById(long id);

    List<StockRemovalResponse> getAll();

    List<StockRemovalResponse> getAllByProduct(long id);

    void delete(long strId, long prodId);


    void transfer(StockRemovalDTO stockRemovalDTO, int magOut, int magIn, long prodId);




}
