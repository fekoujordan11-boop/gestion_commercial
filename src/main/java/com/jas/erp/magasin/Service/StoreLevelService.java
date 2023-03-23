package com.jas.erp.magasin.Service;



import com.jas.erp.magasin.DTO.StoreLevelDTO;
import com.jas.erp.magasin.Entity.StoreLevel;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface StoreLevelService {

    StoreLevel createstorelvl(StoreLevelDTO storeLevelDTO);
    StoreLevel updatestorelvl(StoreLevelDTO storeLevelDTO);
    void deletestorelvl(int id);
//    String generatereport(HttpServletResponse response) throws IOException, JRException;
    String printpdf(HttpServletResponse response)throws IOException;
}
