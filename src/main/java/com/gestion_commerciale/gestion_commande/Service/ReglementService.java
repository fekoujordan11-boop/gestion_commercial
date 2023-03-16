package purchase_management.Service;


import jakarta.servlet.http.HttpServletResponse;
import purchase_management.DTO.ReglementDTO;
import purchase_management.Models.Reglement;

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
