package  com.gestion_commerciale.gestion_magasin.Service;


import com.gestion_commerciale.gestion_magasin.DTO.StoreColumnDTO;
import com.gestion_commerciale.gestion_magasin.Entity.StoreColumn;

public interface StoreColumnService {

    StoreColumn createstcol(StoreColumnDTO storeColumnDTO);
    StoreColumn updatestcol(StoreColumnDTO storeColumnDTO);
    void deletestcol(int id);

}
