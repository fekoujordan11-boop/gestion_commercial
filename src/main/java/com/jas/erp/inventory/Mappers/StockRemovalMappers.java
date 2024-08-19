package com.jas.erp.inventory.Mappers;


import com.jas.erp.inventory.Response.StockEntryUpdateResponse;
import com.jas.erp.inventory.Response.StockRemovalResponse;
import com.jas.erp.inventory.Response.StockRemovalUpdateResponse;
import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.produit.Models.Product;
import org.mapstruct.Mapper;


public interface StockRemovalMappers {

    StockRemovalResponse mapToEntity(StockRemoval stockRemoval);
    StockRemovalUpdateResponse mapToUpdate(StockRemoval stockRemoval, Magasin magasin, Product product);
    StockRemovalResponse mapTogetByid(StockRemoval stockRemoval);
}
