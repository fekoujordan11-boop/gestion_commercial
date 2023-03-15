package purchase_management.Service;


import jakarta.servlet.http.HttpServletResponse;
import purchase_management.DTO.LivraisonDTO;
import purchase_management.Models.Livraison;

import java.io.IOException;
import java.util.List;


public interface LivraisonService {

    Livraison create(LivraisonDTO livraisonDTO);
    Livraison update(LivraisonDTO livraisonDTO);
    void delete(int id);
    List<Livraison> findAll();
    String printpdf(HttpServletResponse response)throws IOException;
}
