package com.gestion_commerciale.gestion_commande.Service.Implements;


import com.gestion_commerciale.gestion_commande.DTO.FactureDTO;
import com.gestion_commerciale.gestion_commande.Models.Facture;
import com.gestion_commerciale.gestion_commande.Repository.FactureRepository;
import com.gestion_commerciale.gestion_commande.Service.FactureService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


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
