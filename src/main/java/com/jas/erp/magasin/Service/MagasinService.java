package com.jas.erp.magasin.Service;

import com.jas.erp.magasin.DTO.MagasinDTO;
import com.jas.erp.magasin.Entity.Magasin;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public interface MagasinService {

    Magasin createmagasin(MagasinDTO magasinDTO);
    Magasin updatemagasin(MagasinDTO magasinDTO);
    void deletemagasin(int id);
//    String generatereport(HttpServletResponse response) throws IOException, JRException;
    String printpdf(HttpServletResponse response, List<Magasin> magasin)throws IOException;

}
