package com.jas.erp.commande.Service;


import com.jas.erp.commande.DTO.LivraisonDetailsDTO;
import com.jas.erp.commande.Models.LivraisonDetails;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


public interface LivraisonDetailsService {


    LivraisonDetails create(LivraisonDetailsDTO livraisonDetailsDTO);
    LivraisonDetails update(LivraisonDetailsDTO livraisonDetailsDTO,int id,int ide);
    void delete(int id);
    List<LivraisonDetails> findAll();
    String printPdf(HttpServletResponse response, List<LivraisonDetails> Lld)throws IOException;

}
