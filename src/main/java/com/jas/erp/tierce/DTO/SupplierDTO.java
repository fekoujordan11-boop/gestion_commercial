package com.jas.erp.tierce.DTO;

import com.jas.erp.commande.Models.Statut;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.Data;

@Data
public class SupplierDTO {

    private long id ;
    private Boolean isdefault;
    private MoralPersonDTO moral_person;
    private Statuts statuts;

}
