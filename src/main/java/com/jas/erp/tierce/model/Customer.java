package com.jas.erp.tierce.model;


import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Cascade;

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
    private DefaultPerson isDefault;
    private Statuts statuts;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn( name="moralperson_id")
    private MoralPerson moral_person;


}
