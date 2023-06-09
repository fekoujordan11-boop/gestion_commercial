package com.jas.erp.tierce.model;

import com.jas.erp.commande.Models.Statut;
import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
    private DefaultPerson isDefault;
    private Statuts statuts;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn( name="moralperson_id" )
    private MoralPerson moral_person;

}
