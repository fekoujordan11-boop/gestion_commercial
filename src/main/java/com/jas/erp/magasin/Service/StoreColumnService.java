package com.jas.erp.magasin.Service;


import com.jas.erp.magasin.DTO.StoreColumnDTO;
import com.jas.erp.magasin.Entity.StoreColumn;

public interface StoreColumnService {

    StoreColumn createsCol(StoreColumnDTO storeColumnDTO);
    StoreColumn updatesCol(StoreColumnDTO storeColumnDTO);
    void deletesCol(int id);

}
