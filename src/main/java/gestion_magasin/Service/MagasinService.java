package gestion_magasin.Service;

import gestion_magasin.DTO.MagasinDTO;
import gestion_magasin.Entity.Magasin;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

public interface MagasinService {

    Magasin createmagasin(MagasinDTO magasinDTO);
    Magasin updatemagasin(MagasinDTO magasinDTO);
    void deletemagasin(int id);
//    String generatereport(HttpServletResponse response) throws IOException, JRException;
    String printpdf(HttpServletResponse response, List<Magasin> magasin)throws IOException;

}
