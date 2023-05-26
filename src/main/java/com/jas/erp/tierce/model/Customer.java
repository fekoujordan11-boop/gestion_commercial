package com.jas.erp.tierce.model;


import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.io.Serializable;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
    private Boolean isdefault;
    private Statuts statut;
    @OneToOne
    @JoinColumn( name="moralperson_id" )
    private MoralPerson moral_person;


}
