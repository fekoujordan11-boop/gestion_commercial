package com.jas.erp.magasin.Service;

import com.jas.erp.magasin.DTO.MagasinDTO;
import com.jas.erp.magasin.Entity.Magasin;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public interface MagasinService {

    Magasin createMagasin(MagasinDTO magasinDTO);
    Magasin updateMagasin(MagasinDTO magasinDTO);
    void deleteMagasin(int id);
    String printPdf(HttpServletResponse response, List<Magasin> magasin)throws IOException;

}
