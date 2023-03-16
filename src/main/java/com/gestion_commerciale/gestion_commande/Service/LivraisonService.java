package com.gestion_commerciale.gestion_commande.Service;




import com.gestion_commerciale.gestion_commande.DTO.LivraisonDTO;
import com.gestion_commerciale.gestion_commande.Models.Livraison;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


public interface LivraisonService {

    Livraison create(LivraisonDTO livraisonDTO);
    Livraison update(LivraisonDTO livraisonDTO);
    void delete(int id);
    List<Livraison> findAll();
    String printpdf(HttpServletResponse response)throws IOException;
}
