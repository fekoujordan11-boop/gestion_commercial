package com.gestion_commerciale.gestion_commande.Service;


import com.gestion_commerciale.gestion_commande.DTO.ReglementDTO;
import com.gestion_commerciale.gestion_commande.Models.Reglement;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Optional;


public interface ReglementService {

    Reglement create(ReglementDTO reglementDTO);
    Reglement update(ReglementDTO reglementDTO);
    Optional<Reglement> confirmpayment(int id);
    List<Reglement> findAll();
    Optional<Reglement> getpayment(int id);
    String printpdf(HttpServletResponse response, List<Reglement> reglement)throws IOException;

}
