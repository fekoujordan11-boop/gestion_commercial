package com.jas.erp.commande.Service;




import com.jas.erp.commande.DTO.CommandeDetailDTO;
import com.jas.erp.commande.Models.CommandeDetails;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public interface CommandeDetailsService {

    CommandeDetails create(CommandeDetailDTO commandeDetailDTO);
    CommandeDetails update(CommandeDetailDTO commandeDetailDTO,int id,int ide);
    void delete(int id);
    List<CommandeDetails> findAll();
    String printPdf(HttpServletResponse response)throws IOException;

}
