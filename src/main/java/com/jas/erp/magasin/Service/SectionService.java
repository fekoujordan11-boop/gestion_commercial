package com.jas.erp.magasin.Service;



import com.jas.erp.magasin.DTO.SectionDTO;
import com.jas.erp.magasin.Entity.Section;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface SectionService {

    Section createSection(SectionDTO sectionDTO, int magId ,long id);
    Section updateSection(SectionDTO sectionDTO, int id, int magId, long perId);
    void deleteSection(int id);
    String printPdf(HttpServletResponse response)throws IOException;
}
