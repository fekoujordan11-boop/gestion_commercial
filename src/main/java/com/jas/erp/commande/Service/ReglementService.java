package com.jas.erp.commande.Service;


import com.jas.erp.commande.DTO.ReglementDTO;
import com.jas.erp.commande.Models.Reglement;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Optional;


public interface ReglementService {

    Reglement create(ReglementDTO reglementDTO,long custId,long supId) throws Exception;
    Reglement update(ReglementDTO reglementDTO);
    void delete(int inId,int payId);
    Optional<Reglement> confirmPayment(int id);
    List<Reglement> findAll();
    Optional<Reglement> getPayment(int id);
    String printPdf(HttpServletResponse response, List<Reglement> reglement)throws IOException;


}
