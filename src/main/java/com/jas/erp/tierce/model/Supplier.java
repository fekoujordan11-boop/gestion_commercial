package com.jas.erp.tierce.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @Enumerated(EnumType.STRING)
    private DefaultPerson isDefault;
    @Enumerated(EnumType.STRING)
    private Statuts status;
    @OneToOne(cascade = CascadeType.ALL)
    private MoralPerson moralPerson;


}
