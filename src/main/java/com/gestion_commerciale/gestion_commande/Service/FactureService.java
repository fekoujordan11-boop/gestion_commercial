package purchase_management.Service;


import purchase_management.DTO.FactureDTO;
import purchase_management.Models.Facture;

import java.util.List;
import java.util.Optional;

public interface FactureService {

    Facture create(FactureDTO factureDTO);
    Facture update(FactureDTO factureDTO);
    List<Facture> findAll();
    Optional<Facture> getInvoice(int id);
}
