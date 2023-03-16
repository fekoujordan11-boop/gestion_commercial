package gestion_magasin.Service;

import gestion_magasin.DTO.SectionDTO;
import gestion_magasin.Entity.Section;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public interface SectionService {

    Section createsection(SectionDTO sectionDTO);
    Section updatesection(SectionDTO sectionDTO);
    void deletesection(int id);
//    String generatereport(HttpServletResponse response) throws IOException, JRException;
    String printpdf(HttpServletResponse response)throws IOException;
}
