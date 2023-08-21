package com.jas.erp.magasin.Service;



import com.jas.erp.magasin.DTO.StoreLevelDTO;
import com.jas.erp.magasin.Entity.StoreLevel;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface StoreLevelService {

    StoreLevel createStoreLvl(StoreLevelDTO storeLevelDTO, int id);
    StoreLevel updateStoreLvl(StoreLevelDTO storeLevelDTO, int levId, int colId);
    void deleteStoreLvl(int id);
    String printPdf(HttpServletResponse response)throws IOException;
}
