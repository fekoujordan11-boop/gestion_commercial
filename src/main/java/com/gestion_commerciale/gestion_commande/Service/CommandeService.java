package com.gestion_commerciale.gestion_commande.Service;


import com.gestion_commerciale.gestion_commande.DTO.CommandeDTO;
import com.gestion_commerciale.gestion_commande.Models.Commande;


import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Optional;


public interface CommandeService {

    Commande create(CommandeDTO commandeDTO);
    Commande update(CommandeDTO commandeDTO);
    void delete(int id);
    List<Commande> findAll();
    Optional<Commande> getOrder(int id);
    String printpdf(HttpServletResponse response)throws IOException;
}
