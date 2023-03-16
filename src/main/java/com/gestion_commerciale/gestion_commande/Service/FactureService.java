package com.gestion_commerciale.gestion_commande.Service;




import com.gestion_commerciale.gestion_commande.DTO.FactureDTO;
import com.gestion_commerciale.gestion_commande.Models.Facture;

import java.util.List;
import java.util.Optional;

public interface FactureService {

    Facture create(FactureDTO factureDTO);
    Facture update(FactureDTO factureDTO);
    List<Facture> findAll();
    Optional<Facture> getInvoice(int id);
}
