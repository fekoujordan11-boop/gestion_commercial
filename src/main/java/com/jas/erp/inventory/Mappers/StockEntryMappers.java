package com.jas.erp.inventory.Mappers;

import com.jas.erp.inventory.Response.StockEntryResponse;
import com.jas.erp.inventory.Response.StockEntryUpdateResponse;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.produit.Models.Product;
import org.mapstruct.Mapper;


public interface StockEntryMappers {

    StockEntryResponse mapTOEntity(StocksEntry stocksEntry);
    StockEntryResponse mapToGetbyId(StocksEntry stocksEntry);
    StockEntryUpdateResponse mapToUpdate(StocksEntry stocksEntry, Magasin magasin, Product product);
}
