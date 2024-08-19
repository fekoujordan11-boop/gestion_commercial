package com.jas.erp.magasin.Service;

import com.jas.erp.magasin.DTO.MagasinDTO;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Response.MagasinResponse;
import com.jas.erp.magasin.Response.MagasinUpdateResponse;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public interface MagasinService {

    MagasinResponse createMagasin(MagasinDTO magasinDTO, long id);
    MagasinUpdateResponse updateMagasin(MagasinDTO magasinDTO, int id, long perId);
    void deleteMagasin(int id);

    List<MagasinResponse> allMagasin();
    String printPdf(HttpServletResponse response, List<Magasin> magasin)throws IOException;

}
