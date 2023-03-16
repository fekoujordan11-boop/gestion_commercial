package purchase_management.Service;


import jakarta.servlet.http.HttpServletResponse;
import purchase_management.DTO.LivraisonDetailsDTO;
import purchase_management.Models.LivraisonDetails;

import java.io.IOException;
import java.util.List;


public interface LivraisonDetailsService {

    LivraisonDetails create(LivraisonDetailsDTO livraisonDetailsDTO);
    LivraisonDetails update(LivraisonDetailsDTO livraisonDetailsDTO);
    void delete(int id);
    List<LivraisonDetails> findAll();
    String printpdf(HttpServletResponse response, List<LivraisonDetails> Lld)throws IOException;

}
