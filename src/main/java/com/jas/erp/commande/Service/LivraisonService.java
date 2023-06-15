package com.jas.erp.commande.Service;




import com.jas.erp.commande.DTO.LivraisonDTO;
import com.jas.erp.commande.Models.Livraison;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


public interface LivraisonService {

    Livraison create(LivraisonDTO livraisonDTO);
    Livraison update(LivraisonDTO livraisonDTO);
    void delete(int id);
    List<Livraison> findAll();
    String printPdf(HttpServletResponse response, int id)throws IOException;
}
