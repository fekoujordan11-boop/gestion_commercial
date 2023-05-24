package com.jas.erp.tierce.DTO;

import com.jas.erp.commande.Models.Statut;
import lombok.Data;

@Data
public class SupplierDTO {

    private long id ;
    private Boolean isdefault;
    private long moral_person;

}
