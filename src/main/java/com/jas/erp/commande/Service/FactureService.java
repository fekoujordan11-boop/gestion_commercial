package com.jas.erp.commande.Service;




import com.jas.erp.commande.DTO.FactureDTO;
import com.jas.erp.commande.Models.Facture;

import java.util.List;
import java.util.Optional;

public interface FactureService {

    Facture create(FactureDTO factureDTO);
    Facture update(FactureDTO factureDTO);
    List<Facture> findAll();
    Optional<Facture> getInvoice(int id);
}
