package com.jas.erp.commande.Service;




import com.jas.erp.commande.DTO.FactureDTO;
import com.jas.erp.commande.Models.Facture;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface FactureService {


    Facture create(FactureDTO factureDTO);
    Facture update(FactureDTO factureDTO);
    List<Facture> findAll();
    Optional<Facture> getInvoice(int id);
    String printpdf(HttpServletResponse response, int id)throws IOException;
}
