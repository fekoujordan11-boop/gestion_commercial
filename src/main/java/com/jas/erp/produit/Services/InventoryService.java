package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.InventoryDTO;
import com.jas.erp.produit.Models.Iventory;


import java.util.List;
import java.util.Optional;

public interface InventoryService {

    Iventory create(InventoryDTO inventoryDTO);
    Iventory update(InventoryDTO inventoryDTO);
    Optional<Iventory> getinv(Long  id);
    List<Iventory> Allinv();
    void deleteinv(Long  id);
}
