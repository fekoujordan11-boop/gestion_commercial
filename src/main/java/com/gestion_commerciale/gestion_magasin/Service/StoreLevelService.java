package  com.gestion_commerciale.gestion_magasin.Service;



import com.gestion_commerciale.gestion_magasin.DTO.StoreLevelDTO;
import com.gestion_commerciale.gestion_magasin.Entity.StoreLevel;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface StoreLevelService {

    StoreLevel createstorelvl(StoreLevelDTO storeLevelDTO);
    StoreLevel updatestorelvl(StoreLevelDTO storeLevelDTO);
    void deletestorelvl(int id);
//    String generatereport(HttpServletResponse response) throws IOException, JRException;
    String printpdf(HttpServletResponse response)throws IOException;
}
