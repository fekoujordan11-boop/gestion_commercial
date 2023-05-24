package com.jas.erp.tierce.DTO;

import com.jas.erp.commande.Models.Statut;
import lombok.Data;

import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Data
public class CustomerDTO {
    private long id ;
    private Boolean isdefault;
    private long moral_person;
}
