package com.jas.erp.magasin.Service;


import com.jas.erp.magasin.DTO.StoreColumnDTO;
import com.jas.erp.magasin.Entity.StoreColumn;

public interface StoreColumnService {

    StoreColumn createsCol(StoreColumnDTO storeColumnDTO,int id);
    StoreColumn updatesCol(StoreColumnDTO storeColumnDTO,int colId, int secId);
    void deletesCol(int id);

}
