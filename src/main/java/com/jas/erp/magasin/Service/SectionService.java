package com.jas.erp.magasin.Service;



import com.jas.erp.magasin.DTO.SectionDTO;
import com.jas.erp.magasin.Entity.Section;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface SectionService {

    Section createSection(SectionDTO sectionDTO);
    Section updateSection(SectionDTO sectionDTO);
    void deleteSection(int id);
    String printPdf(HttpServletResponse response)throws IOException;
}
