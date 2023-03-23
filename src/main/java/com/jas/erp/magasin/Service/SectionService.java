package com.jas.erp.magasin.Service;



import com.jas.erp.magasin.DTO.SectionDTO;
import com.jas.erp.magasin.Entity.Section;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface SectionService {

    Section createsection(SectionDTO sectionDTO);
    Section updatesection(SectionDTO sectionDTO);
    void deletesection(int id);
//    String generatereport(HttpServletResponse response) throws IOException, JRException;
    String printpdf(HttpServletResponse response)throws IOException;
}
