package  com.gestion_commerciale.gestion_magasin.Service;



import com.gestion_commerciale.gestion_magasin.DTO.SectionDTO;
import com.gestion_commerciale.gestion_magasin.Entity.Section;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface SectionService {

    Section createsection(SectionDTO sectionDTO);
    Section updatesection(SectionDTO sectionDTO);
    void deletesection(int id);
//    String generatereport(HttpServletResponse response) throws IOException, JRException;
    String printpdf(HttpServletResponse response)throws IOException;
}
