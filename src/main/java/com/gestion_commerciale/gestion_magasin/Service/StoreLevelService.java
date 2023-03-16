package gestion_magasin.Service;


import gestion_magasin.DTO.StoreLevelDTO;
import gestion_magasin.Entity.StoreLevel;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public interface StoreLevelService {

    StoreLevel createstorelvl(StoreLevelDTO storeLevelDTO);
    StoreLevel updatestorelvl(StoreLevelDTO storeLevelDTO);
    void deletestorelvl(int id);
//    String generatereport(HttpServletResponse response) throws IOException, JRException;
    String printpdf(HttpServletResponse response)throws IOException;
}
