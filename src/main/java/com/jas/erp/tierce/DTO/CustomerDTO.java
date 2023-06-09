package com.jas.erp.tierce.DTO;

import com.jas.erp.commande.Models.Statut;
import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.model.MoralPerson;
import lombok.Data;

import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import java.io.Serializable;

@Data
public class CustomerDTO {
    private long id ;
    private DefaultPerson isDefault;
    private Statuts statuts;
    private MoralPersonDTO moral_person;
}
