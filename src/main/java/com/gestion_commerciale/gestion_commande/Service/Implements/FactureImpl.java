package purchase_management.Service.Implements;


import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import purchase_management.DTO.FactureDTO;
import purchase_management.Models.Facture;
import purchase_management.Repository.FactureRepository;
import purchase_management.Service.FactureService;

import java.util.List;
import java.util.Optional;


@AllArgsConstructor
@Service
public class FactureImpl implements FactureService {

    private final FactureRepository factureRepository;

    @Override
    public Facture create(FactureDTO factureDTO) {
        return null;
    }

    @Override
    public Facture update(FactureDTO factureDTO) {
        return null;
    }

    @Override
    public List<Facture> findAll() {
        return factureRepository.findAll();
    }

    @Override
    public Optional<Facture> getInvoice(int id) {
        return factureRepository.findById(id);
    }
}
