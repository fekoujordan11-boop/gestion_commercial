package com.gestion_commerciale.gestion_commande.Service;


import com.gestion_commerciale.gestion_commande.DTO.LivraisonDetailsDTO;
import com.gestion_commerciale.gestion_commande.Models.LivraisonDetails;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


public interface LivraisonDetailsService {

    LivraisonDetails create(LivraisonDetailsDTO livraisonDetailsDTO);
    LivraisonDetails update(LivraisonDetailsDTO livraisonDetailsDTO);
    void delete(int id);
    List<LivraisonDetails> findAll();
    String printpdf(HttpServletResponse response, List<LivraisonDetails> Lld)throws IOException;

}
