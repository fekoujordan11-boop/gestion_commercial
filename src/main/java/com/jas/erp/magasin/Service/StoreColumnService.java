package com.jas.erp.magasin.Service;


import com.jas.erp.magasin.DTO.StoreColumnDTO;
import com.jas.erp.magasin.Entity.StoreColumn;

public interface StoreColumnService {

    StoreColumn createstcol(StoreColumnDTO storeColumnDTO);
    StoreColumn updatestcol(StoreColumnDTO storeColumnDTO);
    void deletestcol(int id);

}
