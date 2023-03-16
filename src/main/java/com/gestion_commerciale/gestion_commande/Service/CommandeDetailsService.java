package purchase_management.Service;


import jakarta.servlet.http.HttpServletResponse;
import purchase_management.DTO.CommandeDetailDTO;
import purchase_management.Models.CommandeDetails;

import java.io.IOException;
import java.util.List;

public interface CommandeDetailsService {

    CommandeDetails create(CommandeDetailDTO commandeDetailDTO);
    CommandeDetails update(CommandeDetailDTO commandeDetailDTO);
    void delete(int id);
    List<CommandeDetails> findAll();
    String printpdf(HttpServletResponse response)throws IOException;

}
