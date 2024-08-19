package com.jas.erp.magasin.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.jas.erp.tierce.model.RolePerson;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import reactor.util.annotation.Nullable;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Magasin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(updatable = false)
    private String code;
    private String nom;
    private String manager;
    private String location;

    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date dateCreation;
    @Temporal(TemporalType.DATE)
    @UpdateTimestamp
    private Date lastUpdate;

    @OneToMany(mappedBy = "magasin")
    @JsonBackReference
    private List<Section> section;

//    @OneToOne
//    @JsonBackReference
//    private Stock stock;

    @OneToOne
    @Nullable
    private RolePerson rolePerson;
}
