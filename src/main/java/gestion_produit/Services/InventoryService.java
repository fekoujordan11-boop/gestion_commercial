package gestion_produit.Services;

import gestion_produit.DTOS.InventoryDTO;
import gestion_produit.Models.Iventory;


import java.util.List;
import java.util.Optional;

public interface InventoryService {

    Iventory create(InventoryDTO inventoryDTO);
    Iventory update(InventoryDTO inventoryDTO);
    Optional<Iventory> getinv(Long  id);
    List<Iventory> Allinv();
    void deleteinv(Long  id);
}
