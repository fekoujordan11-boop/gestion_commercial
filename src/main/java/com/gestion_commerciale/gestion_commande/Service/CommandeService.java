package purchase_management.Service;


import jakarta.servlet.http.HttpServletResponse;
import purchase_management.DTO.CommandeDTO;
import purchase_management.Models.Commande;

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
