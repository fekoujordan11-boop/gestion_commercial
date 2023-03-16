package com.gestion_commerciale.gestion_commande.Service;




import com.gestion_commerciale.gestion_commande.DTO.CommandeDetailDTO;
import com.gestion_commerciale.gestion_commande.Models.CommandeDetails;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public interface CommandeDetailsService {

    CommandeDetails create(CommandeDetailDTO commandeDetailDTO);
    CommandeDetails update(CommandeDetailDTO commandeDetailDTO);
    void delete(int id);
    List<CommandeDetails> findAll();
    String printpdf(HttpServletResponse response)throws IOException;

}
