package com.jas.erp.tierce.model;

import com.jas.erp.commande.Models.Statut;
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
    @Column(nullable =false)
    private Boolean isdefault;
    @OneToOne  @JoinColumn( name="id" )
    private MoralPerson moralPerson;
    private Statut statut;
    @UpdateTimestamp
    private Date last_update;
    @CreationTimestamp
    private Date creation_date;
}
