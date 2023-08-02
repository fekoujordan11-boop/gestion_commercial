package com.jas.erp.commande.Service;


import com.jas.erp.commande.DTO.CommandeDTO;
import com.jas.erp.commande.Models.Commande;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Optional;


public interface CommandeService {

    Commande create(CommandeDTO commandeDTO, long id);
    Commande update(CommandeDTO commandeDTO, long id);
    void delete(int id);
    List<Commande> findAll();
    Optional<Commande> getOrder(int id);
    String convert(double montant);
    void printPdf(HttpServletResponse response,int id)throws IOException;
}
