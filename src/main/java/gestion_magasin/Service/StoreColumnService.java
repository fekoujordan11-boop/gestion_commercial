package gestion_magasin.Service;


import gestion_magasin.DTO.StoreColumnDTO;
import gestion_magasin.Entity.StoreColumn;

public interface StoreColumnService {

    StoreColumn createstcol(StoreColumnDTO storeColumnDTO);
    StoreColumn updatestcol(StoreColumnDTO storeColumnDTO);
    void deletestcol(int id);

}
